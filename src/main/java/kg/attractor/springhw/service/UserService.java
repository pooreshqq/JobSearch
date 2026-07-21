package kg.attractor.springhw.service;

import kg.attractor.springhw.dto.CreateUserDto;
import kg.attractor.springhw.dto.UserDto;

public interface UserService {
    UserDto findApplicant(Integer id);

    UserDto findUserByName(String name);

    UserDto findUserByPhoneNumber(String phoneNumber);

    UserDto findUserByEmail(String email);

    boolean isUserExists(String email);

    UserDto findEmployer(Integer id);

    void register(CreateUserDto createUserDto);
}
