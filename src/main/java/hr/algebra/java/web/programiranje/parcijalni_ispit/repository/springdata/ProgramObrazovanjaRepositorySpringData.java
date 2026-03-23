package hr.algebra.java.web.programiranje.parcijalni_ispit.repository.springdata;

import hr.algebra.java.web.programiranje.parcijalni_ispit.model.ProgramObrazovanja;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProgramObrazovanjaRepositorySpringData extends JpaRepository<ProgramObrazovanja, Integer> {
}

