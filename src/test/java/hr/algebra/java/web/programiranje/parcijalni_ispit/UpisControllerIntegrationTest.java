package hr.algebra.java.web.programiranje.parcijalni_ispit;

import hr.algebra.java.web.programiranje.parcijalni_ispit.model.Polaznik;
import hr.algebra.java.web.programiranje.parcijalni_ispit.model.ProgramObrazovanja;
import hr.algebra.java.web.programiranje.parcijalni_ispit.model.Upis;
import hr.algebra.java.web.programiranje.parcijalni_ispit.repository.springdata.PolaznikRepositorySpringData;
import hr.algebra.java.web.programiranje.parcijalni_ispit.repository.springdata.ProgramObrazovanjaRepositorySpringData;
import hr.algebra.java.web.programiranje.parcijalni_ispit.repository.springdata.UpisRepositorySpringData;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.core.parameters.P;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class UpisControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private WebApplicationContext webApplicationContext;

    @Autowired
    private UpisRepositorySpringData upisRepository;

    @Autowired
    private PolaznikRepositorySpringData polaznikRepository;

    @Autowired
    private ProgramObrazovanjaRepositorySpringData programObrazovanjaRepository;


    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();
        upisRepository.deleteAll();
    }

    @Test
    void testGetAllUpis() throws Exception {
        Upis upis = new Upis();
        Polaznik polaznik = new Polaznik();
        polaznik.setIme("Ivo");
        polaznik.setPrezime("Ivić");
        Polaznik spremljeniPolaznik = polaznikRepository.save(polaznik);
        upis.setPolaznik(spremljeniPolaznik);
        ProgramObrazovanja programObrazovanja = new ProgramObrazovanja();
        programObrazovanja.setProgramObrazovanjaId(1);
        programObrazovanja.setNaziv("Prvi");
        programObrazovanja.setCsvet(3);
        ProgramObrazovanja spremljeniProgramObrazovanja = programObrazovanjaRepository.save(programObrazovanja);
        upis.setProgramObrazovanja(spremljeniProgramObrazovanja);
        upisRepository.save(upis);

        mockMvc.perform(get("/api/upis"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.*", hasSize(1)));
    }

    @Test
    void testGetUpisById() throws Exception {
        Upis upis = new Upis();
        Polaznik polaznik = new Polaznik();
        polaznik.setPolaznikId(1);
        polaznik.setIme("Ivo");
        polaznik.setPrezime("Ivić");
        Polaznik spremljeniPolaznik = polaznikRepository.save(polaznik);
        upis.setPolaznik(spremljeniPolaznik);
        ProgramObrazovanja programObrazovanja = new ProgramObrazovanja();
        programObrazovanja.setProgramObrazovanjaId(1);
        programObrazovanja.setNaziv("Prvi");
        programObrazovanja.setCsvet(3);
        ProgramObrazovanja spremljeniProgramObrazovanja = programObrazovanjaRepository.save(programObrazovanja);
        upis.setProgramObrazovanja(spremljeniProgramObrazovanja);
        Upis savedUpis = upisRepository.save(upis);

        mockMvc.perform(get("/api/upis/{id}", upis.getUpisId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.upisId").value(savedUpis.getUpisId()))
                .andExpect(jsonPath("$.idPolaznik").value(1))
                .andExpect(jsonPath("$.idProgramObrazovanja").value(1));
    }

    @Test
    void testCreateUpis() throws Exception {
        Upis upis = new Upis();
        Polaznik polaznik = new Polaznik();
        polaznik.setPolaznikId(1);
        polaznik.setIme("Ivo");
        polaznik.setPrezime("Ivić");
        Polaznik spremljeniPolaznik = polaznikRepository.save(polaznik);
        upis.setPolaznik(spremljeniPolaznik);
        ProgramObrazovanja programObrazovanja = new ProgramObrazovanja();
        programObrazovanja.setProgramObrazovanjaId(1);
        programObrazovanja.setNaziv("Prvi");
        programObrazovanja.setCsvet(3);
        ProgramObrazovanja spremljeniProgramObrazovanja = programObrazovanjaRepository.save(programObrazovanja);

        mockMvc.perform(post("/api/upis")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"idProgramObrazovanja\":1, \"idPolaznik\": 1}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.idPolaznik").value(1));
    }

    @Test
    void testUpdateUpis() throws Exception {
        Upis upis = new Upis();
        Polaznik polaznik = new Polaznik();
        polaznik.setPolaznikId(1);
        polaznik.setIme("Ivo");
        polaznik.setPrezime("Ivić");
        Polaznik spremljeniPolaznik = polaznikRepository.save(polaznik);
        upis.setPolaznik(spremljeniPolaznik);
        ProgramObrazovanja programObrazovanja = new ProgramObrazovanja();
        programObrazovanja.setProgramObrazovanjaId(1);
        programObrazovanja.setNaziv("Prvi");
        programObrazovanja.setCsvet(3);
        ProgramObrazovanja spremljeniProgramObrazovanja = programObrazovanjaRepository.save(programObrazovanja);
        upis.setProgramObrazovanja(spremljeniProgramObrazovanja);
        Upis savedUpis = upisRepository.save(upis);

        mockMvc.perform(put("/api/upis/{id}", upis.getUpisId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"idProgramObrazovanja\":1, \"idPolaznik\": 1}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.upisId").value(savedUpis.getUpisId()));
    }

    @Test
    void testDeleteUpis() throws Exception {
        Upis upis = new Upis();
        Polaznik polaznik = new Polaznik();
        polaznik.setIme("Ivo");
        polaznik.setPrezime("Ivić");
        Polaznik spremljeniPolaznik = polaznikRepository.save(polaznik);
        upis.setPolaznik(spremljeniPolaznik);
        ProgramObrazovanja programObrazovanja = new ProgramObrazovanja();
        programObrazovanja.setProgramObrazovanjaId(1);
        programObrazovanja.setNaziv("Prvi");
        programObrazovanja.setCsvet(3);
        ProgramObrazovanja spremljeniProgramObrazovanja = programObrazovanjaRepository.save(programObrazovanja);
        upis.setProgramObrazovanja(spremljeniProgramObrazovanja);
        upisRepository.save(upis);

        mockMvc.perform(delete("/api/upis/{id}", upis.getUpisId()))
                .andExpect(status().isNoContent());
    }
}

