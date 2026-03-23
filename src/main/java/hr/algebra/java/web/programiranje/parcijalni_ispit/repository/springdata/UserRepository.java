package hr.algebra.java.web.programiranje.parcijalni_ispit.repository.springdata;

import hr.algebra.java.web.programiranje.parcijalni_ispit.model.UserInfo;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends CrudRepository<UserInfo, Long> {
    public UserInfo findByUsername(String username);
}
