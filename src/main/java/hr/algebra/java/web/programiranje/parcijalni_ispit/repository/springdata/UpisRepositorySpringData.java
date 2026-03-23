package hr.algebra.java.web.programiranje.parcijalni_ispit.repository.springdata;

import hr.algebra.java.web.programiranje.parcijalni_ispit.model.Upis;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UpisRepositorySpringData extends JpaRepository<Upis, Integer> {
}

