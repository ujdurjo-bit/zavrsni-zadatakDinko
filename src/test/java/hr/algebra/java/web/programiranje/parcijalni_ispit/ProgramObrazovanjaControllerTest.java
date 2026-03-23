package hr.algebra.java.web.programiranje.parcijalni_ispit;

import hr.algebra.java.web.programiranje.parcijalni_ispit.controller.ProgramObrazovanjaController;
import hr.algebra.java.web.programiranje.parcijalni_ispit.dto.ProgramObrazovanjaDTO;
import hr.algebra.java.web.programiranje.parcijalni_ispit.model.ProgramObrazovanja;
import hr.algebra.java.web.programiranje.parcijalni_ispit.service.ProgramObrazovanjaService;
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

class ProgramObrazovanjaControllerTest {

    @InjectMocks
    private ProgramObrazovanjaController programObrazovanjaController;

    @Mock
    private ProgramObrazovanjaService programObrazovanjaService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetAllProgramObrazovanja() {
        List<ProgramObrazovanjaDTO> programs = Arrays.asList(new ProgramObrazovanjaDTO(), new ProgramObrazovanjaDTO());
        when(programObrazovanjaService.getAllPrograms()).thenReturn(programs);

        List<ProgramObrazovanjaDTO> result = programObrazovanjaController.getAllPrograms();

        assertEquals(programs.size(), result.size());
        verify(programObrazovanjaService, times(1)).getAllPrograms();
    }

    @Test
    void testGetProgramObrazovanjaById() {
        ProgramObrazovanjaDTO program = new ProgramObrazovanjaDTO();
        when(programObrazovanjaService.getProgramById(1)).thenReturn(Optional.of(program));

        ResponseEntity<ProgramObrazovanjaDTO> result = programObrazovanjaController.getProgramById(1);

        assertEquals(HttpStatus.OK, result.getStatusCode());
        assertEquals(program, result.getBody());
        verify(programObrazovanjaService, times(1)).getProgramById(1);
    }

    @Test
    void testCreateProgramObrazovanja() {
        ProgramObrazovanjaDTO programDTO = new ProgramObrazovanjaDTO();
        when(programObrazovanjaService.saveProgram(programDTO)).thenReturn(programDTO);

        ResponseEntity<ProgramObrazovanjaDTO> result = programObrazovanjaController.createProgram(programDTO);

        assertEquals(HttpStatus.CREATED, result.getStatusCode());
        assertEquals(programDTO, result.getBody());
        verify(programObrazovanjaService, times(1)).saveProgram(programDTO);
    }

    @Test
    void testUpdateProgramObrazovanja() {
        ProgramObrazovanjaDTO programObrazovanjaDTO = new ProgramObrazovanjaDTO();
        when(programObrazovanjaService.getProgramById(1)).thenReturn(Optional.of(programObrazovanjaDTO));
        when(programObrazovanjaService.updateProgram(programObrazovanjaDTO, 1)).thenReturn(Optional.of(programObrazovanjaDTO));
        when(programObrazovanjaService.saveProgram(programObrazovanjaDTO)).thenReturn(programObrazovanjaDTO);

        ResponseEntity<ProgramObrazovanjaDTO> result = programObrazovanjaController.updateProgram
                (1, programObrazovanjaDTO);

        assertEquals(HttpStatus.OK, result.getStatusCode());
        assertEquals(programObrazovanjaDTO, result.getBody());
        verify(programObrazovanjaService, times(1)).updateProgram(programObrazovanjaDTO, 1);
    }

    @Test
    void testDeleteProgramObrazovanja() {
        ProgramObrazovanjaDTO programObrazovanjaDTO = new ProgramObrazovanjaDTO();
        doNothing().when(programObrazovanjaService).deleteProgram(1);
        when(programObrazovanjaService.getProgramById(1)).thenReturn(Optional.of(programObrazovanjaDTO));

        ResponseEntity<Void> result = programObrazovanjaController.deleteProgram(1);

        assertEquals(HttpStatus.NO_CONTENT, result.getStatusCode());
        verify(programObrazovanjaService, times(1)).deleteProgram(1);
    }
}

