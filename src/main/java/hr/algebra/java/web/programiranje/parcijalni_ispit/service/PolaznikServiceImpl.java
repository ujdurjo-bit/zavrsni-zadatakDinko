package hr.algebra.java.web.programiranje.parcijalni_ispit.service;

import hr.algebra.java.web.programiranje.parcijalni_ispit.dto.PolaznikDTO;
import hr.algebra.java.web.programiranje.parcijalni_ispit.model.Polaznik;
import hr.algebra.java.web.programiranje.parcijalni_ispit.repository.springdata.PolaznikRepositorySpringData;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class PolaznikServiceImpl implements PolaznikService {

    private PolaznikRepositorySpringData polaznikRepositorySpringData;

    public List<PolaznikDTO> getAllPolaznik() {
        return polaznikRepositorySpringData.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public Optional<PolaznikDTO> getPolaznikById(int id) {
        return polaznikRepositorySpringData.findById(id)
                .map(this::convertToDTO);
    }

    public PolaznikDTO savePolaznik(PolaznikDTO polaznikDTO) {
        Polaznik polaznik = convertToEntity(polaznikDTO);
        Polaznik savedPolaznik = polaznikRepositorySpringData.save(polaznik);
        return convertToDTO(savedPolaznik);
    }

    public void deletePolaznik(int id) {
        polaznikRepositorySpringData.deleteById(id);
    }

    @Override
    public Optional<PolaznikDTO> updatePolaznik(PolaznikDTO polaznikDTO, int id) {
        Polaznik polaznik = convertToEntity(polaznikDTO);
        Optional<Polaznik> polaznikToUpdateOptional = polaznikRepositorySpringData.findById(id);
        if(polaznikToUpdateOptional.isPresent()) {
            Polaznik polaznikToUpdate = polaznikToUpdateOptional.get();
            polaznikToUpdate.setIme(polaznik.getIme());
            polaznikToUpdate.setPrezime(polaznik.getPrezime());
            Polaznik updatedPolaznik =
                    polaznikRepositorySpringData.save(polaznikToUpdate);
            return Optional.of(convertToDTO(updatedPolaznik));
        }
        return Optional.empty();
    }

    private PolaznikDTO convertToDTO(Polaznik polaznik) {
        PolaznikDTO polaznikDTO = new PolaznikDTO();
        polaznikDTO.setPolaznikID(polaznik.getPolaznikId());
        polaznikDTO.setIme(polaznik.getIme());
        polaznikDTO.setPrezime(polaznik.getPrezime());
        return polaznikDTO;
    }

    private Polaznik convertToEntity(PolaznikDTO polaznikDTO) {
        Polaznik polaznik = new Polaznik();
        polaznik.setPolaznikId(polaznikDTO.getPolaznikID());
        polaznik.setIme(polaznikDTO.getIme());
        polaznik.setPrezime(polaznikDTO.getPrezime());
        return polaznik;
    }
}

