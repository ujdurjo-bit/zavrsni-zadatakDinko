package hr.algebra.java.web.programiranje.parcijalni_ispit.repository.jdbctemplate;

import hr.algebra.java.web.programiranje.parcijalni_ispit.model.Upis;
import org.springframework.jdbc.core.BeanPropertyRowMapper;

import java.util.List;
import java.util.Optional;

public interface UpisRepository {
    List<Upis> findAll();
    Optional<Upis> findById(int id);
    int save(Upis upis);
    int update(Upis upis);
    int deleteById(int id);
}
