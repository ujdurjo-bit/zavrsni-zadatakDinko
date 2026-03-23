package hr.algebra.java.web.programiranje.parcijalni_ispit;

import hr.algebra.java.web.programiranje.parcijalni_ispit.controller.PolaznikController;
import hr.algebra.java.web.programiranje.parcijalni_ispit.dto.PolaznikDTO;
import hr.algebra.java.web.programiranje.parcijalni_ispit.model.Polaznik;
import hr.algebra.java.web.programiranje.parcijalni_ispit.service.PolaznikService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class PolaznikControllerTest {

    @InjectMocks
    private PolaznikController polaznikController;

    @Mock
    private PolaznikService polaznikService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetAllPolazniks() {
        List<PolaznikDTO> polaznici = Arrays.asList(new PolaznikDTO(), new PolaznikDTO());
        when(polaznikService.getAllPolaznik()).thenReturn(polaznici);

        List<PolaznikDTO> result = polaznikController.getAllPolaznik();

        assertEquals(polaznici.size(), result.size());
        verify(polaznikService, times(1)).getAllPolaznik();
    }

    @Test
    void testGetPolaznikById() {
        PolaznikDTO polaznikDTO = new PolaznikDTO();
        when(polaznikService.getPolaznikById(1)).thenReturn(Optional.of(polaznikDTO));

        ResponseEntity<PolaznikDTO> result = polaznikController.getPolaznikById(1);

        assertEquals(HttpStatus.OK, result.getStatusCode());
        assertEquals(polaznikDTO, result.getBody());
        verify(polaznikService, times(1)).getPolaznikById(1);
    }

    @Test
    void testCreatePolaznik() {
        PolaznikDTO polaznikDTO = new PolaznikDTO();
        when(polaznikService.savePolaznik(polaznikDTO)).thenReturn(polaznikDTO);

        ResponseEntity<PolaznikDTO> result = polaznikController.createPolaznik(polaznikDTO);

        assertEquals(HttpStatus.CREATED, result.getStatusCode());
        assertEquals(polaznikDTO, result.getBody());
        verify(polaznikService, times(1)).savePolaznik(polaznikDTO);
    }

    @Test
    void testUpdatePolaznik() {
        PolaznikDTO polaznikDTO = new PolaznikDTO();
        when(polaznikService.getPolaznikById(1)).thenReturn(Optional.of(polaznikDTO));
        when(polaznikService.updatePolaznik(polaznikDTO, 1)).thenReturn(Optional.of(polaznikDTO));
        when(polaznikService.savePolaznik(polaznikDTO)).thenReturn(polaznikDTO);

        ResponseEntity<PolaznikDTO> result = polaznikController.updatePolaznik(1, polaznikDTO);

        assertEquals(HttpStatus.OK, result.getStatusCode());
        assertEquals(polaznikDTO, result.getBody());
        verify(polaznikService, times(1)).getPolaznikById(1);
        verify(polaznikService, times(1)).updatePolaznik(polaznikDTO, 1);
    }

    @Test
    void testDeletePolaznik() {
        PolaznikDTO polaznikDTO = new PolaznikDTO();
        when(polaznikService.getPolaznikById(1)).thenReturn(Optional.of(polaznikDTO));
        doNothing().when(polaznikService).deletePolaznik(1);

        ResponseEntity<Void> result = polaznikController.deletePolaznik(1);

        assertEquals(HttpStatus.NO_CONTENT, result.getStatusCode());
        verify(polaznikService, times(1)).deletePolaznik(1);
    }
}

