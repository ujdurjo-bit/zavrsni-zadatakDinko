package hr.algebra.java.web.programiranje.parcijalni_ispit.repository.springdata;

import hr.algebra.java.web.programiranje.parcijalni_ispit.model.Polaznik;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PolaznikRepositorySpringData extends JpaRepository<Polaznik, Integer> {
}
