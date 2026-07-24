package kg.attractor.springhw.service.impl;

import kg.attractor.springhw.dao.UserDao;
import kg.attractor.springhw.dto.CreateUserDto;
import kg.attractor.springhw.dto.UserDto;
import kg.attractor.springhw.exception.UserNotFoundException;
import kg.attractor.springhw.model.User;
import kg.attractor.springhw.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserDao userDao;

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
    public boolean isUserExists(String email){
        return userDao.isUserExists(email);
    }

    @Override
    public UserDto findApplicant(Integer id) {
        return userMapper(userDao.findApplicant(id));
    }

    @Override
    public UserDto findEmployer(Integer id) {
        return userMapper(userDao.findEmployer(id));
    }

    @Override
    public void register(CreateUserDto createUserDto) {
        userDao.register(createUserDto);
    }

    @Override
    public List<UserDto> findAllApplicants() {
        return userDao.getAllApplicants()
                .stream()
                .map(this::userMapper)
                .toList();
    }

    @Override
    public List<UserDto> findAllEmployers() {
        return userDao.getAllEmployers()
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
                .accountType(user.getAccountType()).build();
    }
}
