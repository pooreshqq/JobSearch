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
        return vacancyDao.findActiveVacancies().stream()
                .map(this::vacancyMapper)
                .toList();
    }

    @Override
    public List<VacancyDto> findVacanciesByCategory(Integer id) {
        return vacancyDao.findVacanciesByCategory(id).stream()
                .map(this::vacancyMapper)
                .toList();
    }

    @Override
    public void apply(Integer vacancyId, Integer resumeId) {
        vacancyDao.findVacancyById(vacancyId).orElseThrow(VacancyNotFoundException::new);
        resumeDao.findResumeById(resumeId).orElseThrow(ResumeNotFoundException::new);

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
    public List<VacancyDto> findEmployerVacancies(Integer id) {
        return vacancyDao.findEmployerVacancies(id)
                .stream()
                .map(this::vacancyMapper)
                .toList();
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
                .isActive(vacancy.getIsActive())
                .authorId(vacancy.getAuthorId())
                .createdDate(vacancy.getCreatedDate())
                .updateTime(vacancy.getUpdateTime())
                .build();
    }
}
