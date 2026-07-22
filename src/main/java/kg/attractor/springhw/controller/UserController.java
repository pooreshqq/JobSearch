package kg.attractor.springhw.controller;


import kg.attractor.springhw.dto.CreateUserDto;
import kg.attractor.springhw.dto.UserDto;
import kg.attractor.springhw.service.impl.UserServiceImpl;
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

    @GetMapping("/applicants/{id}")
    public UserDto findApplicant(@PathVariable Integer id){
        return userService.findApplicant(id);
    }

    @GetMapping("/employers/{id}")
    public UserDto findEmployer(@PathVariable Integer id){
        return userService.findEmployer(id);
    }

    @PostMapping("/register")
    public ResponseEntity<Void> register(@RequestBody CreateUserDto createUserDto){
        userService.register(createUserDto);

        return ResponseEntity.status(HttpStatus.OK).build();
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
}