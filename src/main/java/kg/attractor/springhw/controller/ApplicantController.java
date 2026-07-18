package kg.attractor.springhw.controller;

import kg.attractor.springhw.dto.UserDto;
import kg.attractor.springhw.models.Resume;
import kg.attractor.springhw.models.User;
import kg.attractor.springhw.models.Vacancie;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("applicants")
public class ApplicantController {
    @PostMapping("/resumes")
    public ResponseEntity<Void> createResume(Resume resume){
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PutMapping("/resumes/{id}")
    public ResponseEntity<Void> editResume(@PathVariable Integer id){
        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @DeleteMapping("/resumes/{id}")
    public ResponseEntity<Void> deleteResume(@PathVariable Integer id){
        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @GetMapping("/vacancies")
    public ResponseEntity<List<Vacancie>> findActiveVacancies(){
        return ResponseEntity.ok(new ArrayList<>());
    }

    @GetMapping("/vacancies/category/{id}")
    public ResponseEntity<List<Vacancie>> findVacanciesFromCategories(@PathVariable Integer id){
        return ResponseEntity.ok(new ArrayList<>());
    }

    @PostMapping("/vacancies/{id}/apply")
    public ResponseEntity<Void> apply(@PathVariable Integer id){
        return ResponseEntity.status(HttpStatus.OK).build();

    }

    @GetMapping("/employers/{id}")
    public ResponseEntity<UserDto> findEmployer(@PathVariable Integer id){
        return ResponseEntity.ok(new UserDto());
    }
}
