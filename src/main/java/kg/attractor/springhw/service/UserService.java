package kg.attractor.springhw.service;

import kg.attractor.springhw.dto.CreateUserDto;
import kg.attractor.springhw.dto.UserDto;

import java.util.List;

public interface UserService {
    UserDto findApplicant(Integer id);

    UserDto findUserByName(String name);

    UserDto findUserByPhoneNumber(String phoneNumber);

    UserDto findUserByEmail(String email);

    boolean isUserExists(String email);

    UserDto findEmployer(Integer id);

    void register(CreateUserDto createUserDto);

    List<UserDto> findAllApplicants();

    List<UserDto> findAllEmployers();

    List<UserDto> findAllUsers();
}
