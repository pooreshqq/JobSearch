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

    @GetMapping("/{id}/resumes")
    public List<ResumeDto> getAllApplicantResumes(@PathVariable Integer id){
        return resumeService.getApplicantResumes(id);
    }

    @GetMapping("/{id}/vacancies")
    public List<VacancyDto> getEmployerVacancies(@PathVariable Integer id){
        return vacancyService.getEmployerVacancies(id);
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

    @GetMapping("/applicants/{id}/resumes")
    public List<ResumeDto> findApplicantsResumes(@PathVariable Integer id){
        return userService.findApplicantsResumes(id);
    }

    @GetMapping("/applicants/{id}/applied_vacancies")
    public List<VacancyDto> findApplicantsAppliedVacancies(@PathVariable Integer id){
        return userService.findApplicantsAppliedVacancies(id);
    }

    @GetMapping("/applicants/{id}")
    public UserDto findApplicant(@PathVariable Integer id){
        return userService.findApplicant(id);
    }

    @GetMapping("/employers/{id}")
    public UserDto findEmployer(@PathVariable Integer id){
        return userService.findEmployer(id);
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

    @PutMapping("/{id}")
    public ResponseEntity<Void> editUser(@RequestBody CreateUserDto createUserDto, @PathVariable Integer id){
        userService.editUser(createUserDto, id);

        return ResponseEntity.status(HttpStatus.OK).build();
    }


}