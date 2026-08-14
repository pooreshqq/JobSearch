package kg.attractor.springhw.dao;

import kg.attractor.springhw.dto.CreateVacancyDto;
import kg.attractor.springhw.model.User;
import kg.attractor.springhw.model.Vacancy;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class VacancyDao {
    private final JdbcTemplate jdbcTemplate;

    public List<Vacancy> findVacancyByAppliedUser(Integer id){
        String sql = "select * from VACANCIES where ID in (select VACANCY_ID from RESPONDED_APPLICANTS where RESUME_ID in (select ID from RESUMES where APPLICANT_ID = ?))";

        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Vacancy.class), id);
    }

    public List<Vacancy> findActiveVacancies(){
        String sql = "select * from VACANCIES where IS_ACTIVE = true";

        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Vacancy.class));
    }

    public List<Vacancy> findAllVacancies(){
        String sql = "select * from VACANCIES";

        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Vacancy.class));
    }

    public List<Vacancy> findVacanciesByCategory(Integer id){
        String sql = "select * from VACANCIES where CATEGORY_ID = ?";

        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Vacancy.class), id);
    }

    public void apply(Integer vacancyId, Integer resumeId) {
        String sql = "insert into RESPONDED_APPLICANTS(RESUME_ID, VACANCY_ID) values (?, ?)";

        jdbcTemplate.update(sql, resumeId, vacancyId);
    }

    public void createVacancy(CreateVacancyDto createVacancyDto) {
        String sql = "insert into VACANCIES(NAME, DESCRIPTION, CATEGORY_ID, SALARY, EXP_FROM, EXP_TO, IS_ACTIVE, AUTHOR_ID, CREATED_DATE, UPDATE_TIME) values(?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        jdbcTemplate.update(sql, createVacancyDto.getName(), createVacancyDto.getDescription(), createVacancyDto.getCategoryId(), createVacancyDto.getSalary(), createVacancyDto.getExpFrom(), createVacancyDto.getExpTo(), createVacancyDto.isActive(), createVacancyDto.getAuthorId(), createVacancyDto.getCreatedDate(), createVacancyDto.getUpdateTime());
    }

    public void editVacancy(Integer id, CreateVacancyDto createVacancyDto) {
        String sql = "update VACANCIES set NAME = ?, DESCRIPTION = ?, CATEGORY_ID = ?, SALARY = ?, EXP_FROM = ?, EXP_TO = ?, IS_ACTIVE = ?, AUTHOR_ID = ?, CREATED_DATE = ?, UPDATE_TIME = ? where ID = ?";

        jdbcTemplate.update(sql, createVacancyDto.getName(), createVacancyDto.getDescription(), createVacancyDto.getCategoryId(), createVacancyDto.getSalary(), createVacancyDto.getExpFrom(), createVacancyDto.getExpTo(), createVacancyDto.isActive(), createVacancyDto.getAuthorId(), createVacancyDto.getCreatedDate(), createVacancyDto.getUpdateTime(), id);
    }

    public void deleteVacancy(Integer id) {
        String sql = "delete from VACANCIES where ID = ?";
        jdbcTemplate.update(sql, id);
    }

    public List<Vacancy> findEmployerVacancies(Integer id) {
        String sql = "select * from VACANCIES where AUTHOR_ID = (select ID from USERS where ID = ? and  USER_TYPE_ID = (select ID from USER_TYPES where TYPE = 'Employer'))";

        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Vacancy.class), id);
    }

    public List<Vacancy> findAppliedVacanciesByApplicant(Integer applicantId) {
        String sql = "select * from VACANCIES where ID in (select ID from RESPONDED_APPLICANTS where RESUME_ID in (select ID from RESUMES where APPLICANT_ID = (select ID from USERS where ID = ? and USER_TYPE_ID = (select ID from USER_TYPES where TYPE = 'Applicant'))))";

        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Vacancy.class),applicantId);
    }
}
