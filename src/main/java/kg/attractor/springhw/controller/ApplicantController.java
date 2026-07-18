package kg.attractor.springhw.controller;

import kg.attractor.springhw.models.Resume;
import kg.attractor.springhw.models.Vacancie;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("applicants")
public class ApplicantController {
    @PostMapping("/resumes")
    public HttpStatus createResume(Resume resume){
        return HttpStatus.OK;
    }

    @PutMapping("/resumes/{id}")
    public HttpStatus editResume(@PathVariable Integer id){
        return HttpStatus.OK;
    }

    @DeleteMapping("/resumes/{id}")
    public HttpStatus deleteResume(@PathVariable Integer id){
        return HttpStatus.OK;
    }

    @GetMapping("/vacancies")
    public List<Vacancie> getActiveVacancies(){
        return new ArrayList<Vacancie>();
    }

    @GetMapping("/vacancies/category/{id}")
    public List<Vacancie> getVacanciesFromCategorie(@PathVariable Integer id){
        return new ArrayList<Vacancie>();
    }

    @PostMapping("/vacancies/{id}/apply")
    public HttpStatus apply(@PathVariable Integer id){
        return HttpStatus.OK;
    }

    @GetMapping("/employers/{id}")
    public HttpStatus findEmployer(@PathVariable Integer id){
        return HttpStatus.OK;
    }
}
