package kg.attractor.springhw.service.impl;

import kg.attractor.springhw.dao.ResumeDao;
import kg.attractor.springhw.dao.VacancyDao;
import kg.attractor.springhw.dto.CreateVacancyDto;
import kg.attractor.springhw.dto.VacancyDto;
import kg.attractor.springhw.model.User;
import kg.attractor.springhw.model.Vacancy;
import kg.attractor.springhw.service.VacancyService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VacancyServiceImpl implements VacancyService {
    private final VacancyDao vacancyDao;

    @Override
    public List<VacancyDto> findActiveVacancies() {
        var vacancies = vacancyDao.findActiveVacancies();
        return vacancies.stream()
                .map(this::vacancyMapper)
                .toList();
    }

    @Override
    public List<VacancyDto> findVacanciesByCategory(Integer id) {
        var vacancies = vacancyDao.findVacanciesByCategory(id);
        return vacancies.stream()
                .map(this::vacancyMapper)
                .toList();
    }

    @Override
    public List<User> findApplicants(Integer id) {
        return vacancyDao.findApplicants(id);
    }

    @Override
    public void apply(Integer vacancyId, Integer resumeId) {
        vacancyDao.apply(vacancyId, resumeId);
    }

    @Override
    public void createVacancy(CreateVacancyDto createVacancyDto) {
        vacancyDao.createVacancy(createVacancyDto);
    }

    @Override
    public void editVacancy(Integer id, CreateVacancyDto createVacancyDto) {
        vacancyDao.editVacancy(id, createVacancyDto);
    }

    @Override
    public void deleteVacancy(Integer id) {
        vacancyDao.deleteVacancy(id);
    }

    private VacancyDto vacancyMapper(Vacancy vacancy){
        return VacancyDto.builder()
                .id(vacancy.getId())
                .name(vacancy.getName())
                .description(vacancy.getDescription())
                .categoryId(vacancy.getCategoryId())
                .salary(vacancy.getSalary())
                .expFrom(vacancy.getExpFrom())
                .expTo(vacancy.getExpTo())
                .isActive(vacancy.isActive())
                .authorId(vacancy.getAuthorId())
                .createdDate(vacancy.getCreatedDate())
                .updateTime(vacancy.getUpdateTime())
                .build();
    }
}
