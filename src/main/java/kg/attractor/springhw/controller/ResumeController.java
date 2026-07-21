package kg.attractor.springhw.controller;

import kg.attractor.springhw.dto.ResumeDto;
import kg.attractor.springhw.dto.UserDto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/resumes")
public class ResumeController {
    @GetMapping
    public List<ResumeDto> getAllResumes(){
        return new ArrayList<>();
    }

    @GetMapping("/category/{id}")
    public List<ResumeDto> gettAllResumesFromCategory(@PathVariable Integer id){
        return new ArrayList<>();
    }

    @GetMapping("/{id}/applicants")
    public List<UserDto> getApplicantsFromResumes(){
        return new ArrayList<>();
    }

    @PostMapping
    public ResponseEntity<Void> createResume(@RequestBody ResumeDto resumeDto){
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> editResume(@PathVariable Integer id, @RequestBody ResumeDto resumeDto){
        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteResume(@PathVariable Integer id){
        return ResponseEntity.status(HttpStatus.OK).build();
    }
}
