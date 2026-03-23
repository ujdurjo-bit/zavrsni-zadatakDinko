package hr.algebra.java.web.programiranje.parcijalni_ispit.service;

import hr.algebra.java.web.programiranje.parcijalni_ispit.dto.ProgramObrazovanjaDTO;
import hr.algebra.java.web.programiranje.parcijalni_ispit.dto.UpisDTO;
import hr.algebra.java.web.programiranje.parcijalni_ispit.model.Upis;

import java.util.List;
import java.util.Optional;

public interface UpisService {
    List<UpisDTO> getAllUpis();
    Optional<UpisDTO> getUpisById(int id);
    UpisDTO saveUpis(UpisDTO upisDTO);
    void deleteUpis(int id);
    Optional<UpisDTO> updateUpis(UpisDTO upisDTO, int id);
}
