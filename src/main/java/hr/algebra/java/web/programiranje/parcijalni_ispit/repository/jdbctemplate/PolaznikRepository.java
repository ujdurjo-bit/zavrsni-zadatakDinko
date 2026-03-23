package hr.algebra.java.web.programiranje.parcijalni_ispit.repository.jdbctemplate;

import hr.algebra.java.web.programiranje.parcijalni_ispit.model.Polaznik;

import java.util.List;
import java.util.Optional;

public interface PolaznikRepository {
    List<Polaznik> findAll();
    Optional<Polaznik> findById(int id);
    int save(Polaznik polaznik);
    int update(Polaznik polaznik);
    int deleteById(int id);
}
