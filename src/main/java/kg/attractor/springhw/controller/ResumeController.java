package kg.attractor.springhw.controller;

import kg.attractor.springhw.dto.CreateResumeDto;
import kg.attractor.springhw.dto.ResumeDto;
import kg.attractor.springhw.dto.UserDto;
import kg.attractor.springhw.service.impl.ResumeServiceImpl;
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
    private final ResumeServiceImpl resumeService;

    @GetMapping
    public List<ResumeDto> getAllResumes(){
        return resumeService.getAllResumes();
    }

    @GetMapping("/category/{id}")
    public List<ResumeDto> getAllResumesByCategory(@PathVariable Integer id){
        return resumeService.getAllResumesByCategory(id);
    }

    @GetMapping("/applicant/{id}")
    public List<ResumeDto> getAllApplicantResumes(@PathVariable Integer id){
        return resumeService.getApplicantResumes(id);
    }

    @GetMapping("/{id}")
    public ResumeDto getResumeById(@PathVariable Integer id){
        return resumeService.getResumeById(id);
    }

    @PostMapping
    public ResponseEntity<Void> createResume(@RequestBody CreateResumeDto createResumeDto){
        resumeService.createResume(createResumeDto);

        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> editResume(@PathVariable Integer id, @RequestBody CreateResumeDto createResumeDto){
        resumeService.editResume(id, createResumeDto);

        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteResume(@PathVariable Integer id){
        resumeService.deleteResume(id);

        return ResponseEntity.status(HttpStatus.OK).build();
    }
}
