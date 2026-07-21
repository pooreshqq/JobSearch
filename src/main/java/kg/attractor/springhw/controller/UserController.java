package kg.attractor.springhw.controller;


import kg.attractor.springhw.dto.UserDto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequiredArgsConstructor
@RequestMapping("/users")
public class UserController {
    @GetMapping("/applicants/{id}")
    public UserDto findApplicant(@PathVariable Integer id){
        return new UserDto();
    }

    @GetMapping("/employers/{id}")
    public UserDto findEmployer(@PathVariable Integer id){
        return new UserDto();
    }

    @PostMapping("/register")
    public ResponseEntity<Void> register(@RequestBody UserDto userDto){
        return ResponseEntity.status(HttpStatus.OK).build();
    }
}