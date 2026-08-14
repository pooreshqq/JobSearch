package kg.attractor.springhw.service.impl;

import kg.attractor.springhw.dao.UserDao;
import kg.attractor.springhw.dao.VacancyDao;
import kg.attractor.springhw.dto.CreateUserDto;
import kg.attractor.springhw.dto.ResumeDto;
import kg.attractor.springhw.dto.UserDto;
import kg.attractor.springhw.dto.VacancyDto;
import kg.attractor.springhw.exception.UserAlreadyExistsException;
import kg.attractor.springhw.exception.UserNotFoundException;
import kg.attractor.springhw.exception.VacancyNotFoundException;
import kg.attractor.springhw.model.Resume;
import kg.attractor.springhw.model.User;
import kg.attractor.springhw.model.Vacancy;
import kg.attractor.springhw.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserDao userDao;
    private final VacancyDao vacancyDao;

    @Override
    public UserDto findUserByName(String name){
        return userMapper(userDao.findUserByName(name).orElseThrow(UserNotFoundException::new));
    }

    @Override
    public UserDto findUserByPhoneNumber(String phoneNumber){
        return userMapper(userDao.findUserByPhoneNumber(phoneNumber).orElseThrow(UserNotFoundException::new));
    }

    @Override
    public UserDto findUserByEmail(String email){
        return userMapper(userDao.findUserByEmail(email).orElseThrow(UserNotFoundException::new));
    }

    @Override
    public Boolean isUserExists(String email) {
        return userDao.isUserExists(email);
    }

    @Override
    public UserDto findApplicant(Integer applicantId) {
        return userMapper(userDao.findApplicant(applicantId).orElseThrow(UserNotFoundException::new));
    }

    @Override
    public UserDto findEmployer(Integer id) {
        return userMapper(userDao.findEmployer(id).orElseThrow(UserNotFoundException::new));
    }

    @Override
    public void register(CreateUserDto createUserDto) {
        if(!userDao.isUserExists(createUserDto.getEmail())){
            userDao.register(createUserDto);
        } else{
            throw new UserAlreadyExistsException();
        }

    }

    @Override
    public List<UserDto> findAllApplicants() {
        return userDao.findAllApplicants()
                .stream()
                .map(this::userMapper)
                .toList();
    }

    @Override
    public List<UserDto> findAllEmployers() {
        return userDao.findAllEmployers()
                .stream()
                .map(this::userMapper)
                .toList();
    }

    @Override
    public List<UserDto> findAllUsers() {
        return userDao.findAllUsers()
                .stream()
                .map(this::userMapper)
                .toList();
    }

    @Override
    public List<UserDto> findApplicantsByVacancyId(Integer vacancyId) {
        vacancyDao.findVacancyById(vacancyId).orElseThrow(VacancyNotFoundException::new);

        return userDao.findApplicantsByVacancyId(vacancyId)
                .stream()
                .map(this::userMapper)
                .toList();
    }

    private ResumeDto resumeMapper(Resume resume){
        return ResumeDto.builder()
                .id(resume.getId())
                .applicantId(resume.getApplicantId())
                .name(resume.getName())
                .categoryId(resume.getCategoryId())
                .salary(resume.getSalary())
                .isActive(resume.getIsActive())
                .createdDate(resume.getCreatedDate())
                .updateTime(resume.getUpdateTime())
                .build();
    }

    private UserDto userMapper(User user){
        return UserDto.builder()
                .id(user.getId())
                .name(user.getName())
                .surname(user.getSurname())
                .age(user.getAge())
                .email(user.getEmail())
                .password(user.getPassword())
                .phoneNumber(user.getPhoneNumber())
                .avatar(user.getAvatar())
                .userTypeId(user.getUserTypeId()).build();
    }

    private VacancyDto vacancyMapper(Vacancy vacancy){
        return VacancyDto.builder()
                .id(vacancy.getId())
                .name(vacancy.getName())
                .description(vacancy.getDescription())
                .categoryId(vacancy.getCategoryId())
                .salary(vacancy.getSalary())
                .expFrom(vacancy.getExpFrom())
                .expTo(vacancy.getExpTo())
                .isActive(vacancy.getIsActive())
                .authorId(vacancy.getAuthorId())
                .createdDate(vacancy.getCreatedDate())
                .updateTime(vacancy.getUpdateTime())
                .build();
    }

    @Override
    public void editUser(CreateUserDto createUserDto, Integer userId) {
        userDao.findUserById(userId).orElseThrow(UserNotFoundException::new);

        userDao.editUser(createUserDto, userId);
    }
}
