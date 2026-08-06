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
    public List<VacancyDto> getActiveVacancies(){
        return vacancyService.findActiveVacancies();
    }

    @GetMapping("/category/{id}")
    public List<VacancyDto> getVacanciesByCategory(@PathVariable Integer id){
        return vacancyService.findVacanciesByCategory(id);
    }

    @GetMapping("/employer/{id}")
    public List<VacancyDto> getEmployerVacancies(@PathVariable Integer id){
        return vacancyService.getEmployerVacancies(id);
    }

    @GetMapping("{id}/applicants")
    public List<User> getApplicants(@PathVariable Integer id){
        return vacancyService.findApplicants(id);
    }

    @PostMapping("/{id}/apply")
    public ResponseEntity<Void> apply(@PathVariable Integer vacancyId, @RequestBody Integer resumeId){
        vacancyService.apply(vacancyId, resumeId);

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
