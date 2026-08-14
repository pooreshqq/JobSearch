package kg.attractor.springhw.service;

import kg.attractor.springhw.dto.CreateVacancyDto;
import kg.attractor.springhw.dto.VacancyDto;
import kg.attractor.springhw.model.User;

import java.util.List;

public interface VacancyService {
    List<VacancyDto> findActiveVacancies();

    List<VacancyDto> findVacanciesByCategory(Integer id);

    void apply(Integer vacancyId, Integer resumeId);

    void createVacancy(CreateVacancyDto createVacancyDto);

    void editVacancy(Integer id, CreateVacancyDto createVacancyDto);

    void deleteVacancy(Integer id);

    List<VacancyDto> findEmployerVacancies(Integer id);

    List<VacancyDto> findAppliedVacanciesByApplicant(Integer applicantId);
}
