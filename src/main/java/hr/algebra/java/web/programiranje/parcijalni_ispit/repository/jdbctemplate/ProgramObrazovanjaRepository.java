package hr.algebra.java.web.programiranje.parcijalni_ispit.repository.jdbctemplate;

import hr.algebra.java.web.programiranje.parcijalni_ispit.model.ProgramObrazovanja;
import org.springframework.jdbc.core.BeanPropertyRowMapper;

import java.util.List;
import java.util.Optional;

public interface ProgramObrazovanjaRepository {
    List<ProgramObrazovanja> findAll();
    Optional<ProgramObrazovanja> findById(int id);
    int save(ProgramObrazovanja programObrazovanja);
    int update(ProgramObrazovanja programObrazovanja);
    int deleteById(int id);
}
