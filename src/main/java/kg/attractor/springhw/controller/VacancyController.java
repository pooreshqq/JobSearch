package kg.attractor.springhw.controller;

import kg.attractor.springhw.dto.CreateVacancyDto;
import kg.attractor.springhw.dto.VacancyDto;
import kg.attractor.springhw.model.User;
import kg.attractor.springhw.service.impl.VacancyServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/vacancies")
public class VacancyController {
    private final VacancyServiceImpl vacancyService;

    @GetMapping()
    public List<VacancyDto> findActiveVacancies(){
        return vacancyService.findActiveVacancies();
    }

    @GetMapping("/category/{id}")
    public List<VacancyDto> findVacanciesByCategory(@PathVariable Integer id){
        return vacancyService.findVacanciesByCategory(id);
    }

    @GetMapping("/applicant/{applicantId}")
    public List<VacancyDto> findAppliedVacanciesByApplicant(@PathVariable Integer applicantId){
        return vacancyService.findAppliedVacanciesByApplicant(applicantId);
    }

    @PostMapping("/{id}/apply")
    public ResponseEntity<Void> apply(@PathVariable Integer id, @RequestBody Integer resumeId){
        vacancyService.apply(id, resumeId);

        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @PostMapping
    public ResponseEntity<Void> createVacancy(@RequestBody CreateVacancyDto createVacancyDto){
        vacancyService.createVacancy(createVacancyDto);

        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @PutMapping("{id}")
    public ResponseEntity<Void> editVacancy(@PathVariable Integer id, @RequestBody CreateVacancyDto createVacancyDto){
        vacancyService.editVacancy(id, createVacancyDto);

        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> deleteVacancy(@PathVariable Integer id){
        vacancyService.deleteVacancy(id);

        return ResponseEntity.status(HttpStatus.OK).build();
    }
}
