package kg.attractor.springhw.controller;

import kg.attractor.springhw.models.Resume;
import kg.attractor.springhw.models.User;
import kg.attractor.springhw.models.Vacancy;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("employers")
public class EmployerController {
    @PostMapping("/vacancies")
    public ResponseEntity<Void> createVacancies(@RequestBody Vacancy vacancy){
        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @PutMapping("/vacancies/{id}")
    public ResponseEntity<Void> editVacancy(@PathVariable Integer id, @RequestBody Vacancy editedVacancy) {
        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @DeleteMapping("/vacancies/{id}")
    public ResponseEntity<Void> deleteVacancy(@PathVariable Integer id){
        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @GetMapping("/resumes")
    public ResponseEntity<List<Resume>> findAllResumes(){
        return ResponseEntity.ok(new ArrayList<>());
    }

    @GetMapping("/resumes/category/{id}")
    public ResponseEntity<List<Resume>> findResumesFromCategory(@PathVariable Integer id){
        return ResponseEntity.ok(new ArrayList<>());
    }

    @GetMapping("/vacancies/{id}/applicants")
    public ResponseEntity<List<User>> findApplicantsFromVacancy(@PathVariable Integer id){
        return ResponseEntity.ok(new ArrayList<>());
    }

    @GetMapping("/applicants/{id}")
    public ResponseEntity<User> findApplicant(@PathVariable Integer id){
        return ResponseEntity.ok(new User());
    }
}
