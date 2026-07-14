package kg.attractor.springhw.controller;

import kg.attractor.springhw.models.Vacancie;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("employers")
public class EmployerController {
    @PostMapping("/vacancies")
    public HttpStatus createVacancies(Vacancie vacancie){
        return HttpStatus.OK;
    }

    @PutMapping("/vacancies/{id}")
    public HttpStatus editVacancy(@PathVariable Integer id, @RequestBody Vacancie vacancy) {
        return HttpStatus.OK;
    }


}
