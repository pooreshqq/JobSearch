package kg.attractor.springhw.controller;

import kg.attractor.springhw.dto.VacancyDto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/vacancies")
public class VacancyController {
    @GetMapping()
    public List<VacancyDto> getActiveVacancies(){
        return new ArrayList<>();
    }

    @GetMapping("/category/{id}")
    public List<VacancyDto> getVacanciesFromCategory(@PathVariable Integer id){
        return new ArrayList<>();
    }

    @PostMapping("/{id}/apply")
    public ResponseEntity<Void> apply(@PathVariable Integer id){
        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @PostMapping
    public ResponseEntity<Void> createVacancy(@RequestBody VacancyDto vacancyDto){
        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @PutMapping("{id}")
    public ResponseEntity<Void> editVacancy(@PathVariable Integer id, @RequestBody VacancyDto vacancyDto){
        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> deleteVacancy(@PathVariable Integer id){
        return ResponseEntity.status(HttpStatus.OK).build();
    }
}
