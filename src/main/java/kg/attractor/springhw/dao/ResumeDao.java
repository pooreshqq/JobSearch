package kg.attractor.springhw.dao;

import kg.attractor.springhw.dao.mappers.ResumeMapper;
import kg.attractor.springhw.dto.CreateResumeDto;
import kg.attractor.springhw.dto.VacancyDto;
import kg.attractor.springhw.model.Resume;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.support.DataAccessUtils;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@Component
public class ResumeDao {
    private final JdbcTemplate jdbcTemplate;

    public List<Resume> findResumesByCategory(Integer categoryId){
        String sql = "select * from RESUMES where CATEGORY_ID = ?";

        return jdbcTemplate.query(sql, new ResumeMapper(), categoryId);
    }

    public List<Resume> findAllResumes() {
        String sql = "select * from RESUMES";

        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Resume.class));
    }

    public void createResume(CreateResumeDto createResumeDto) {
        String sql = "insert into RESUMES(APPLICANT_ID, NAME, CATEGORY_ID, SALARY, CREATED_DATE, UPDATE_TIME) values(?, ?, ?, ?, ?, ?)";
        jdbcTemplate.update(sql,createResumeDto.getApplicantId(), createResumeDto.getName(), createResumeDto.getCategoryId(), createResumeDto.getSalary(), createResumeDto.getCreatedDate(), createResumeDto.getUpdateTime());
    }

    public void editResume(Integer resumeId, CreateResumeDto createResumeDto) {
        String sql = "update RESUMES set APPLICANT_ID = ?, NAME = ?, CATEGORY_ID = ?, SALARY = ?, IS_ACTIVE = ?, CREATED_DATE = ?, UPDATE_TIME = ? where ID = ?";

        jdbcTemplate.update(sql, createResumeDto.getApplicantId(), createResumeDto.getName(), createResumeDto.getCategoryId(), createResumeDto.getSalary(), createResumeDto.isActive(), createResumeDto.getCreatedDate(), createResumeDto.getUpdateTime(), resumeId);
    }

    public void deleteResume(Integer resumeId) {
        String sql = "delete from RESUMES where ID = ?";

        jdbcTemplate.update(sql, resumeId);
    }

    public Optional<Resume> findResumeById(Integer resumeId) {
        String sql = "select * from RESUMES where ID = ?";

        return Optional.ofNullable(
                DataAccessUtils.singleResult(
                        jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Resume.class), resumeId)
                )
        );
    }

    public List<Resume> findApplicantResumes(Integer applicantId) {
        String sql = "select * from RESUMES where APPLICANT_ID = (select ID from USERS where ID = ? and  USER_TYPE_ID = (select ID from USER_TYPES where TYPE = 'Applicant'))";
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Resume.class), applicantId);
    }
}
