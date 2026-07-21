package kg.attractor.springhw.dao;

import kg.attractor.springhw.model.User;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.support.DataAccessUtils;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class UserDao {
    private final JdbcTemplate jdbcTemplate;

    public Optional<User> findUserByName(String name){
        String sql = "select * from USERS "
                + "where NAME = ?";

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

    public boolean isUserExists(String email){
        String sql = "select exists(select email from USERS where EMAIL = ?)";

        return jdbcTemplate.queryForObject(sql, new BeanPropertyRowMapper<>(Boolean.class), email);
    }

}
