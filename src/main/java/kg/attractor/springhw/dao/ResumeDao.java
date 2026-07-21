package kg.attractor.springhw.dao;

import kg.attractor.springhw.dao.mappers.ResumeMapper;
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
}
