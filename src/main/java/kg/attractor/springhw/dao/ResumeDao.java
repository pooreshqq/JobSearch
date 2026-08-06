package kg.attractor.springhw.dao;

import kg.attractor.springhw.dao.mappers.ResumeMapper;
import kg.attractor.springhw.dto.CreateResumeDto;
import kg.attractor.springhw.model.Resume;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import java.util.List;

@RequiredArgsConstructor
@Component
public class ResumeDao {
    private final JdbcTemplate jdbcTemplate;

    public List<Resume> findResumesByCategory(Integer id){
        String sql = "select * from RESUMES where CATEGORY_ID = ?";

        return jdbcTemplate.query(sql, new ResumeMapper(), id);
    }

    public List<Resume> findResumesByUser(Integer id){
        String sql = "select * from RESUMES where APPLICANT_ID = ?";

        return jdbcTemplate.query(sql, new ResumeMapper(), id);
    }

    public List<Resume> findAllResumes() {
        String sql = "select * from RESUMES";

        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Resume.class));
    }

    public void createResume(CreateResumeDto createResumeDto) {
        String sql = "insert into RESUMES(APPLICANT_ID, NAME, CATEGORY_ID, SALARY, CREATED_DATE, UPDATE_TIME) values(?, ?, ?, ?, ?, ?)";
        jdbcTemplate.update(sql,createResumeDto.getApplicantId(), createResumeDto.getName(), createResumeDto.getCategoryId(), createResumeDto.getSalary(), createResumeDto.getCreatedDate(), createResumeDto.getUpdateTime());
    }

    public void editResume(Integer id, CreateResumeDto createResumeDto) {
        String sql = "update RESUMES set APPLICANT_ID = ?, NAME = ?, CATEGORY_ID = ?, SALARY = ?, IS_ACTIVE = ?, CREATED_DATE = ?, UPDATE_TIME = ? where ID = ?";

        jdbcTemplate.update(sql, createResumeDto.getApplicantId(), createResumeDto.getName(), createResumeDto.getCategoryId(), createResumeDto.getSalary(), createResumeDto.isActive(), createResumeDto.getCreatedDate(), createResumeDto.getUpdateTime(), id);
    }

    public void deleteResume(Integer id) {
        String sql = "delete from RESUMES where ID = ?";

        jdbcTemplate.update(sql, id);
    }

    public Resume getResumeById(Integer id) {
        String sql = "select * from RESUMES where ID = ?";

        return jdbcTemplate.queryForObject(sql, new BeanPropertyRowMapper<>(Resume.class), id);
    }

    public List<Resume> getApplicantResumes(Integer id) {
        String sql = "select * from RESUMES where APPLICANT_ID = (select ID from USERS where ID = ? and  USER_TYPE_ID = (select ID from USER_TYPES where TYPE = 'Applicant'))";
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Resume.class), id);
    }
}
