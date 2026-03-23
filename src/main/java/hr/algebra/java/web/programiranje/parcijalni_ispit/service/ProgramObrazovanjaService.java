package hr.algebra.java.web.programiranje.parcijalni_ispit.service;

import hr.algebra.java.web.programiranje.parcijalni_ispit.dto.PolaznikDTO;
import hr.algebra.java.web.programiranje.parcijalni_ispit.dto.ProgramObrazovanjaDTO;
import hr.algebra.java.web.programiranje.parcijalni_ispit.model.ProgramObrazovanja;

import java.util.List;
import java.util.Optional;

public interface ProgramObrazovanjaService {
    List<ProgramObrazovanjaDTO> getAllPrograms();
    Optional<ProgramObrazovanjaDTO> getProgramById(int id);
    ProgramObrazovanjaDTO saveProgram(ProgramObrazovanjaDTO programObrazovanjaDTO);
    void deleteProgram(int id);
    Optional<ProgramObrazovanjaDTO> updateProgram(ProgramObrazovanjaDTO programObrazovanjaDTO, int id);
}
