package hr.algebra.java.web.programiranje.parcijalni_ispit;

import hr.algebra.java.web.programiranje.parcijalni_ispit.controller.UpisController;
import hr.algebra.java.web.programiranje.parcijalni_ispit.dto.PolaznikDTO;
import hr.algebra.java.web.programiranje.parcijalni_ispit.dto.UpisDTO;
import hr.algebra.java.web.programiranje.parcijalni_ispit.service.UpisService;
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

public class UpisControllerTest {

    @InjectMocks
    private UpisController upisController;

    @Mock
    private UpisService upisService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetAllUpis() {
        List<UpisDTO> upisi = Arrays.asList(new UpisDTO(), new UpisDTO());
        when(upisService.getAllUpis()).thenReturn(upisi);

        List<UpisDTO> result = upisController.getAllUpis();

        assertEquals(upisi.size(), result.size());
        verify(upisService, times(1)).getAllUpis();
    }

    @Test
    void testGetUpisById() {
        UpisDTO upisDTO = new UpisDTO();
        when(upisService.getUpisById(1)).thenReturn(Optional.of(upisDTO));

        ResponseEntity<UpisDTO> result = upisController.getUpisById(1);

        assertEquals(HttpStatus.OK, result.getStatusCode());
        assertEquals(upisDTO, result.getBody());
        verify(upisService, times(1)).getUpisById(1);
    }

    @Test
    void testCreateUpis() {
        UpisDTO upisDTO = new UpisDTO();
        when(upisService.saveUpis(upisDTO)).thenReturn(upisDTO);

        ResponseEntity<UpisDTO> result = upisController.createUpis(upisDTO);

        assertEquals(HttpStatus.CREATED, result.getStatusCode());
        assertEquals(upisDTO, result.getBody());
        verify(upisService, times(1)).saveUpis(upisDTO);
    }

    @Test
    void testUpdateUpis() {
        UpisDTO upisDTO = new UpisDTO();
        when(upisService.getUpisById(1)).thenReturn(Optional.of(upisDTO));
        when(upisService.updateUpis(upisDTO, 1)).thenReturn(Optional.of(upisDTO));
        when(upisService.saveUpis(upisDTO)).thenReturn(upisDTO);

        ResponseEntity<UpisDTO> result = upisController.updateUpis(1, upisDTO);

        assertEquals(HttpStatus.OK, result.getStatusCode());
        assertEquals(upisDTO, result.getBody());
        verify(upisService, times(1)).getUpisById(1);
        verify(upisService, times(1)).updateUpis(upisDTO, 1);
    }

    @Test
    void testDeleteUpis() {
        UpisDTO upisDTO = new UpisDTO();
        when(upisService.getUpisById(1)).thenReturn(Optional.of(upisDTO));
        doNothing().when(upisService).deleteUpis(1);

        ResponseEntity<Void> result = upisController.deleteUpis(1);

        assertEquals(HttpStatus.NO_CONTENT, result.getStatusCode());
        verify(upisService, times(1)).deleteUpis(1);
    }
}

