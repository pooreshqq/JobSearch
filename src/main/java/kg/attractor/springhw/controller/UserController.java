package kg.attractor.springhw.controller;


import jakarta.validation.Valid;
import kg.attractor.springhw.dto.CreateUserDto;
import kg.attractor.springhw.dto.ResumeDto;
import kg.attractor.springhw.dto.UserDto;
import kg.attractor.springhw.dto.VacancyDto;
import kg.attractor.springhw.service.impl.ResumeServiceImpl;
import kg.attractor.springhw.service.impl.UserServiceImpl;
import kg.attractor.springhw.service.impl.VacancyServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequiredArgsConstructor
@RequestMapping("/users")
public class UserController {
    private final UserServiceImpl userService;
    private final ResumeServiceImpl resumeService;
    private final VacancyServiceImpl vacancyService;

    @GetMapping("/{employerId}/vacancies")
    public List<VacancyDto> findEmployerVacancies(@PathVariable Integer employerId){
        return vacancyService.findEmployerVacancies(employerId);
    }

    @GetMapping("/search_by_name")
    public UserDto findUserByName(@RequestParam String name){
        return userService.findUserByName(name);
    }

    @GetMapping("/search_by_email")
    public UserDto findUserByEmail(@RequestParam String email){
        return userService.findUserByEmail(email);
    }

    @GetMapping("/search_by_phone_number")
    public UserDto findUserByPhoneNumber(@RequestParam String phoneNumber){
        return userService.findUserByPhoneNumber(phoneNumber);
    }

    @GetMapping("/is_user_exists")
    public Boolean isUserExists(@RequestParam String email){
        return userService.isUserExists(email);
    }

    @GetMapping("/vacancy/{vacancyId}")
    public List<UserDto> findApplicantsByVacancyId(@PathVariable Integer vacancyId){
        return userService.findApplicantsByVacancyId(vacancyId);
    }

    @GetMapping("/applicants/{applicantId}")
    public UserDto findApplicant(@PathVariable Integer applicantId){
        return userService.findApplicant(applicantId);
    }

    @GetMapping("/employers/{employerId}")
    public UserDto findEmployer(@PathVariable Integer employerId){
        return userService.findEmployer(employerId);
    }

    @GetMapping("/applicants")
    public List<UserDto> findAllApplicants(){
        return userService.findAllApplicants();
    }

    @GetMapping("/employers")
    public List<UserDto> findAllEmployers(){
        return userService.findAllEmployers();
    }

    @GetMapping
    public List<UserDto> findAllUsers(){
        return userService.findAllUsers();
    }

    @PostMapping("/register")
    public ResponseEntity<Void> register(@Valid @RequestBody CreateUserDto createUserDto){
        userService.register(createUserDto);

        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @PutMapping("/{userId}")
    public ResponseEntity<Void> editUser(@RequestBody CreateUserDto createUserDto, @PathVariable Integer userId){
        userService.editUser(createUserDto, userId);

        return ResponseEntity.status(HttpStatus.OK).build();
    }


}