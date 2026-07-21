package kg.attractor.springhw.service.impl;

import kg.attractor.springhw.dao.UserDao;
import kg.attractor.springhw.dto.UserDto;
import kg.attractor.springhw.exception.UserNotFoundException;
import kg.attractor.springhw.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserDao userDao;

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

    public boolean isUserExists(String email){
        return userDao.isUserExists(email);
    }
}
