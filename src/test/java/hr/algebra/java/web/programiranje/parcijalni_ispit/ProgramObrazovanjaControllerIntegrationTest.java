package hr.algebra.java.web.programiranje.parcijalni_ispit;

import hr.algebra.java.web.programiranje.parcijalni_ispit.model.ProgramObrazovanja;
import hr.algebra.java.web.programiranje.parcijalni_ispit.repository.jdbctemplate.ProgramObrazovanjaRepository;
import hr.algebra.java.web.programiranje.parcijalni_ispit.repository.springdata.ProgramObrazovanjaRepositorySpringData;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class ProgramObrazovanjaControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private WebApplicationContext webApplicationContext;

    @Autowired
    private ProgramObrazovanjaRepositorySpringData programObrazovanjaRepository;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();
        programObrazovanjaRepository.deleteAll();
    }

    @Test
    void testGetAllProgramObrazovanja() throws Exception {
        ProgramObrazovanja program = new ProgramObrazovanja();
        program.setNaziv("Program1");
        program.setCsvet(1);
        programObrazovanjaRepository.save(program);

        mockMvc.perform(get("/api/program"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].naziv").value("Program1"));
    }

    @Test
    void testGetProgramObrazovanjaById() throws Exception {
        ProgramObrazovanja program = new ProgramObrazovanja();
        program.setNaziv("Program1");
        program.setCsvet(1);
        programObrazovanjaRepository.save(program);

        mockMvc.perform(get("/api/program/{id}", program.getProgramObrazovanjaId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.naziv").value("Program1"));
    }

    @Test
    void testCreateProgramObrazovanja() throws Exception {
        ProgramObrazovanja program = new ProgramObrazovanja();
        program.setNaziv("Program2");
        program.setCsvet(2);

        mockMvc.perform(post("/api/program")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"naziv\":\"Program2\",\"csvet\":2}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.naziv").value("Program2"));
    }

    @Test
    void testUpdateProgramObrazovanja() throws Exception {
        ProgramObrazovanja program = new ProgramObrazovanja();
        program.setNaziv("Program1");
        program.setCsvet(1);
        ProgramObrazovanja savedProgram = programObrazovanjaRepository.save(program);

        mockMvc.perform(put("/api/program/{id}", savedProgram.getProgramObrazovanjaId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"naziv\":\"Updated\",\"csvet\":3}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.naziv").value("Updated"));
    }
    @Test
    void testDeleteProgramObrazovanja() throws Exception {
        ProgramObrazovanja program = new ProgramObrazovanja();
        program.setNaziv("Program1");
        program.setCsvet(1);
        ProgramObrazovanja savedProgram = programObrazovanjaRepository.save(program);

        mockMvc.perform(delete("/api/program/{id}", savedProgram.getProgramObrazovanjaId()))
                .andExpect(status().isNoContent());
    }
}
