package kg.attractor.springhw.service.impl;

import kg.attractor.springhw.dao.UserDao;
import kg.attractor.springhw.dto.CreateUserDto;
import kg.attractor.springhw.dto.UserDto;
import kg.attractor.springhw.exception.UserNotFoundException;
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
        var user = userDao.findUserByName(name).orElseThrow(UserNotFoundException::new);

        return UserDto.builder()
                .id(user.getId())
                .name(user.getName())
                .surname(user.getSurname())
                .accountType(user.getAccountType())
                .email(user.getEmail())
                .avatar(user.getAvatar())
                .age(user.getAge())
                .phoneNumber(user.getPhoneNumber())
                .password(user.getPassword()).build();
    }

    @Override
    public UserDto findUserByPhoneNumber(String phoneNumber){
        var user = userDao.findUserByPhoneNumber(phoneNumber).orElseThrow(UserNotFoundException::new);

        return UserDto.builder()
                .id(user.getId())
                .name(user.getName())
                .surname(user.getSurname())
                .accountType(user.getAccountType())
                .email(user.getEmail())
                .avatar(user.getAvatar())
                .age(user.getAge())
                .phoneNumber(user.getPhoneNumber())
                .password(user.getPassword()).build();
    }

    @Override
    public UserDto findUserByEmail(String email){
        var user = userDao.findUserByEmail(email).orElseThrow(UserNotFoundException::new);

        return UserDto.builder()
                .id(user.getId())
                .name(user.getName())
                .surname(user.getSurname())
                .accountType(user.getAccountType())
                .email(user.getEmail())
                .avatar(user.getAvatar())
                .age(user.getAge())
                .phoneNumber(user.getPhoneNumber())
                .password(user.getPassword()).build();
    }

    @Override
    public boolean isUserExists(String email){
        return userDao.isUserExists(email);
    }

    @Override
    public UserDto findApplicant(Integer id) {
        var user = userDao.findApplicant(id);

        return UserDto.builder()
                .id(user.getId())
                .name(user.getName())
                .surname(user.getSurname())
                .age(user.getAge())
                .email(user.getEmail())
                .password(user.getPassword())
                .phoneNumber(user.getPhoneNumber())
                .avatar(user.getAvatar())
                .accountType(user.getAccountType())
                .build();
    }

    @Override
    public UserDto findEmployer(Integer id) {
        var user = userDao.findEmployer(id);

        return UserDto.builder()
                .id(user.getId())
                .name(user.getName())
                .surname(user.getSurname())
                .age(user.getAge())
                .email(user.getEmail())
                .password(user.getPassword())
                .phoneNumber(user.getPhoneNumber())
                .avatar(user.getAvatar())
                .accountType(user.getAccountType())
                .build();
    }

    @Override
    public void register(CreateUserDto createUserDto) {
        userDao.register(createUserDto);
    }

    @Override
    public List<UserDto> findAllApplicants() {
        var applicants = userDao.getAllApplicants();

        return applicants.stream()
                .map(e -> UserDto.builder()
                        .id(e.getId())
                        .name(e.getName())
                        .surname(e.getSurname())
                        .age(e.getAge())
                        .email(e.getEmail())
                        .password(e.getPassword())
                        .phoneNumber(e.getPhoneNumber())
                        .avatar(e.getAvatar())
                        .accountType(e.getAccountType()).build()).toList();
    }

    @Override
    public List<UserDto> findAllEmployers() {
        var employers = userDao.getAllEmployers();

        return employers.stream()
                .map(e -> UserDto.builder()
                        .id(e.getId())
                        .name(e.getName())
                        .surname(e.getSurname())
                        .age(e.getAge())
                        .email(e.getEmail())
                        .password(e.getPassword())
                        .phoneNumber(e.getPhoneNumber())
                        .avatar(e.getAvatar())
                        .accountType(e.getAccountType()).build()).toList();
    }
}
