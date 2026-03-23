package hr.algebra.java.web.programiranje.parcijalni_ispit.repository.springdata;

import hr.algebra.java.web.programiranje.parcijalni_ispit.model.RefreshToken;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RefreshTokenRepository extends CrudRepository<RefreshToken, Integer> {
    Optional<RefreshToken> findByToken(String token);
}
