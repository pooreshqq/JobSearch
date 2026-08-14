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

    @GetMapping("/category/{categoryId}")
    public List<VacancyDto> findVacanciesByCategory(@PathVariable Integer categoryId){
        return vacancyService.findVacanciesByCategory(categoryId);
    }

    @GetMapping("/applicant/{applicantId}")
    public List<VacancyDto> findAppliedVacanciesByApplicant(@PathVariable Integer applicantId){
        return vacancyService.findAppliedVacanciesByApplicant(applicantId);
    }

    @PostMapping("/{vacancyId}/apply")
    public ResponseEntity<Void> apply(@PathVariable Integer vacancyId, @RequestBody Integer resumeId){
        vacancyService.apply(vacancyId, resumeId);

        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @PostMapping
    public ResponseEntity<Void> createVacancy(@RequestBody CreateVacancyDto createVacancyDto){
        vacancyService.createVacancy(createVacancyDto);

        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @PutMapping("{vacancyId}")
    public ResponseEntity<Void> editVacancy(@PathVariable Integer vacancyId, @RequestBody CreateVacancyDto createVacancyDto){
        vacancyService.editVacancy(vacancyId, createVacancyDto);

        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @DeleteMapping("{vacancyId}")
    public ResponseEntity<Void> deleteVacancy(@PathVariable Integer vacancyId){
        vacancyService.deleteVacancy(vacancyId);

        return ResponseEntity.status(HttpStatus.OK).build();
    }
}
