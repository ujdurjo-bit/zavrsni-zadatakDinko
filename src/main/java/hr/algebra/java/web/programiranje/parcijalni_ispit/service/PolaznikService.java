package hr.algebra.java.web.programiranje.parcijalni_ispit.service;

import hr.algebra.java.web.programiranje.parcijalni_ispit.dto.PolaznikDTO;
import hr.algebra.java.web.programiranje.parcijalni_ispit.model.Polaznik;

import java.util.List;
import java.util.Optional;

public interface PolaznikService {
    List<PolaznikDTO> getAllPolaznik();
    Optional<PolaznikDTO> getPolaznikById(int id);
    PolaznikDTO savePolaznik(PolaznikDTO polaznikDTO);
    void deletePolaznik(int id);
    Optional<PolaznikDTO> updatePolaznik(PolaznikDTO polaznikDTO, int id);
}
