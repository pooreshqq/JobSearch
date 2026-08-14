package kg.attractor.springhw.dao;

import kg.attractor.springhw.dto.CreateUserDto;
import kg.attractor.springhw.dto.ResumeDto;
import kg.attractor.springhw.dto.UserDto;
import kg.attractor.springhw.dto.VacancyDto;
import kg.attractor.springhw.model.Resume;
import kg.attractor.springhw.model.User;
import kg.attractor.springhw.model.Vacancy;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.support.DataAccessUtils;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class UserDao {
    private final JdbcTemplate jdbcTemplate;
    private final NamedParameterJdbcTemplate namedParameterJdbcTemplate;

    public Optional<User> findUserByName(String name){
        String sql = "select * from USERS where NAME = ?";

        return Optional.ofNullable(
                DataAccessUtils.singleResult(
                        jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(User.class), name)
                )
        );
    }

    public Optional<User> findUserByPhoneNumber(String phoneNumber){
        String sql = "select * from USERS "
                + "where PHONE_NUMBER = ?";

        return Optional.ofNullable(
                DataAccessUtils.singleResult(
                        jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(User.class), phoneNumber)
                )
        );
    }

    public Optional<User> findUserByEmail(String email){
        String sql = "select * from USERS "
                + "where EMAIL = ?";

        return Optional.ofNullable(
                DataAccessUtils.singleResult(
                        jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(User.class), email)
                )
        );
    }


    public Integer isUserExists(String email){
        String sql = "select COUNT(ID) from USERS where EMAIL = ?";

        return jdbcTemplate.queryForObject(sql, Integer.class, email);
    }

    public Optional<User> findApplicant(Integer id) {
        String sql = "select * from USERS where ID = ? and USER_TYPE_ID = (select ID from USER_TYPES where TYPE = 'Applicant')";

        return Optional.ofNullable(
                DataAccessUtils.singleResult(
                        jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(User.class), id)
                )
        );
    }

    public Optional<User> findEmployer(Integer id) {
        String sql = "select * from USERS where ID = ? and  USER_TYPE_ID = (select ID from USER_TYPES where TYPE = 'Employer')";

        return Optional.ofNullable(
                DataAccessUtils.singleResult(
                        jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(User.class), id)
                )
        );

    }

    public void register(CreateUserDto createUserDto) {
        String sql = "insert into USERS(NAME, SURNAME, AGE, EMAIL, PASSWORD, PHONE_NUMBER, AVATAR, USER_TYPE_ID) values(?, ?, ?, ?, ?, ?, ?, ?)";

        jdbcTemplate.update(sql, createUserDto.getName(), createUserDto.getSurname(), createUserDto.getAge(), createUserDto.getEmail(), createUserDto.getPassword(), createUserDto.getPhoneNumber(), createUserDto.getAvatar(), createUserDto.getUserTypeId());
    }

    public List<User> getAllApplicants() {
        String sql = "select * from USERS where  USER_TYPE_ID = (select ID from USER_TYPES where TYPE = 'Applicant')";

        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(User.class));
    }

    public List<User> getAllEmployers() {
        String sql = "select * from USERS where  USER_TYPE_ID = (select ID from USER_TYPES where TYPE = 'Employer')";
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(User.class));
    }

    public List<User> findAllUsers() {
        String sql = "select * from USERS";

        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(User.class));
    }

    public List<Resume> findApplicantResumes(Integer id) {
        String sql = "select * from RESUMES where APPLICANT_ID in (select ID from USERS where ID = ? and  USER_TYPE_ID = (select ID from USER_TYPES where TYPE = 'Applicant'))";

        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Resume.class), id);
    }

    public List<Vacancy> findApplicantsAppliedVacancies(Integer id) {
        String sql = "select * from VACANCIES where ID in (select VACANCY_ID from RESPONDED_APPLICANTS where RESUME_ID in (select ID from RESUMES where APPLICANT_ID = (select ID from USERS where ID = ? and  USER_TYPE_ID = (select ID from USER_TYPES where TYPE = 'Applicant'))))";

        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Vacancy.class), id);
    }

    public void editUser(CreateUserDto createUserDto, Integer id) {
        String sql = "update USERS set NAME = :name, "
                + "SURNAME = :surname, "
                + "AGE = :age, "
                + "EMAIL = :email, "
                + "PASSWORD = :password, "
                + "PHONE_NUMBER = :phone_number, "
                + "AVATAR = :avatar, "
                + "USER_TYPE_ID = :user_type_id "
                + "where ID = :id";

        namedParameterJdbcTemplate.update(
                sql,
                new MapSqlParameterSource()
                        .addValue("id", id)
                        .addValue("name", createUserDto.getName())
                        .addValue("surname", createUserDto.getSurname())
                        .addValue("age", createUserDto.getAge())
                        .addValue("email", createUserDto.getEmail())
                        .addValue("password", createUserDto.getPassword())
                        .addValue("phone_number", createUserDto.getPhoneNumber())
                        .addValue("avatar", createUserDto.getAvatar())
                        .addValue("user_type_id", createUserDto.getUserTypeId()));
    }

    public Optional<User> findUserById(Integer id) {
        String sql = "select * from USERS where ID = ?";

        return Optional.ofNullable(
                DataAccessUtils.singleResult(
                        jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(User.class), id)
                )
        );

    }
}
