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

    @GetMapping("/applicant/{applicantId}")
    public List<ResumeDto> findApplicantResumes(@PathVariable Integer applicantId){
        return resumeService.findApplicantResumes(applicantId);
    }

    @GetMapping
    public List<ResumeDto> findAllResumes(){
        return resumeService.findAllResumes();
    }

    @GetMapping("/category/{categoryId}")
    public List<ResumeDto> findAllResumesByCategory(@PathVariable Integer categoryId){
        return resumeService.findAllResumesByCategory(categoryId);
    }

    @GetMapping("/{resumeId}")
    public ResumeDto findResumeById(@PathVariable Integer resumeId){
        return resumeService.findResumeById(resumeId);
    }

    @PostMapping
    public ResponseEntity<Void> createResume(@RequestBody CreateResumeDto createResumeDto){
        resumeService.createResume(createResumeDto);

        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @PutMapping("/{resumeId}")
    public ResponseEntity<Void> editResume(@PathVariable Integer resumeId, @RequestBody CreateResumeDto createResumeDto){
        resumeService.editResume(resumeId, createResumeDto);

        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @DeleteMapping("/{resumeId}")
    public ResponseEntity<Void> deleteResume(@PathVariable Integer resumeId){
        resumeService.deleteResume(resumeId);

        return ResponseEntity.status(HttpStatus.OK).build();
    }
}
