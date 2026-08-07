package kg.attractor.springhw.service;

import kg.attractor.springhw.dto.CreateUserDto;
import kg.attractor.springhw.dto.ResumeDto;
import kg.attractor.springhw.dto.UserDto;
import kg.attractor.springhw.dto.VacancyDto;
import kg.attractor.springhw.model.Resume;

import java.util.List;

public interface UserService {
    UserDto findApplicant(Integer id);

    UserDto findUserByName(String name);

    UserDto findUserByPhoneNumber(String phoneNumber);

    UserDto findUserByEmail(String email);

    Boolean isUserExists(String email);

    UserDto findEmployer(Integer id);

    void register(CreateUserDto createUserDto);

    List<UserDto> findAllApplicants();

    List<UserDto> findAllEmployers();

    List<UserDto> findAllUsers();

    List<ResumeDto> findApplicantsResumes(Integer id);

    List<VacancyDto> findApplicantsAppliedVacancies(Integer id);

    void editUser(CreateUserDto createUserDto, Integer id);
}
