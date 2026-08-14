package kg.attractor.springhw.service.impl;

    import kg.attractor.springhw.dao.CategoryDao;
import kg.attractor.springhw.dao.ResumeDao;
import kg.attractor.springhw.dao.UserDao;
import kg.attractor.springhw.dao.VacancyDao;
import kg.attractor.springhw.dto.CreateVacancyDto;
import kg.attractor.springhw.dto.VacancyDto;
import kg.attractor.springhw.exception.CategoryNotFoundException;
import kg.attractor.springhw.exception.ResumeNotFoundException;
import kg.attractor.springhw.exception.UserNotFoundException;
import kg.attractor.springhw.exception.VacancyNotFoundException;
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
    private final UserDao userDao;
    private final ResumeDao resumeDao;
    private final CategoryDao categoryDao;

    @Override
    public List<VacancyDto> findActiveVacancies() {
        return vacancyDao.findActiveVacancies().stream()
                .map(this::vacancyMapper)
                .toList();
    }

    @Override
    public List<VacancyDto> findVacanciesByCategory(Integer categoryId) {
        categoryDao.findCategoryById(categoryId).orElseThrow(CategoryNotFoundException::new);

        return vacancyDao.findVacanciesByCategory(categoryId).stream()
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
    public void editVacancy(Integer vacancyId, CreateVacancyDto createVacancyDto) {
        vacancyDao.findVacancyById(vacancyId).orElseThrow(VacancyNotFoundException::new);

        vacancyDao.editVacancy(vacancyId, createVacancyDto);
    }

    @Override
    public List<VacancyDto> findEmployerVacancies(Integer employerId) {
        userDao.findEmployer(employerId).orElseThrow(UserNotFoundException::new);

        return vacancyDao.findEmployerVacancies(employerId)
                .stream()
                .map(this::vacancyMapper)
                .toList();
    }

    @Override
    public List<VacancyDto> findAppliedVacanciesByApplicant(Integer applicantId) {
        userDao.findApplicant(applicantId);

        return vacancyDao.findAppliedVacanciesByApplicant(applicantId)
                .stream()
                .map(this::vacancyMapper)
                .toList();
    }

    @Override
    public void deleteVacancy(Integer vacancyId) {
        vacancyDao.findVacancyById(vacancyId).orElseThrow(VacancyNotFoundException::new);
        vacancyDao.deleteVacancy(vacancyId);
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
