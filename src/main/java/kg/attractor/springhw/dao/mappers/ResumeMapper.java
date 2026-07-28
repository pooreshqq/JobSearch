package kg.attractor.springhw.dao.mappers;

import kg.attractor.springhw.model.Resume;
import kg.attractor.springhw.model.User;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;


public class ResumeMapper implements RowMapper<Resume> {

    @Override
    public Resume mapRow(ResultSet rs, int rowNum) throws SQLException {
        Resume resume = new Resume();
        resume.setId(rs.getInt("id"));
        resume.setApplicantId(rs.getInt("applicant_id"));
        resume.setName(rs.getString("name"));
        resume.setCategoryId(rs.getInt("category_id"));
        resume.setSalary(rs.getDouble("salary"));
        resume.setIsActive(rs.getBoolean("is_active"));
        resume.setCreatedDate(rs.getObject("created_date", LocalDateTime.class));
        resume.setUpdateTime(rs.getObject("update_time", LocalDateTime.class));
        return resume;
    }
}
