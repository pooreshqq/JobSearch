package kg.attractor.springhw.dao;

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

    public List<Vacancy> findAllVacancies(){
        String sql = "select * from VACANCIES";

        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Vacancy.class));
    }

    public List<Vacancy> findVacanciesByCategory(Integer id){
        String sql = "select * from VACANCIES where CATEGORY_ID = ?";

        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Vacancy.class), id);
    }

    public List<User> findApplicants(Integer id){
        String sql = "select * from USERS where ID in (select APPLICANT_ID from RESUMES where ID in (select RESUME_ID from RESPONDED_APPLICANTS where VACANCY_ID = ?))";

        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(User.class), id);
    }
}
