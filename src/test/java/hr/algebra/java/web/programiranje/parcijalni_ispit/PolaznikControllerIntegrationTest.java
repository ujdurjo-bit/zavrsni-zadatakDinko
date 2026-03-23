package hr.algebra.java.web.programiranje.parcijalni_ispit;

import hr.algebra.java.web.programiranje.parcijalni_ispit.model.Polaznik;
import hr.algebra.java.web.programiranje.parcijalni_ispit.repository.jdbctemplate.PolaznikRepository;
import hr.algebra.java.web.programiranje.parcijalni_ispit.repository.springdata.PolaznikRepositorySpringData;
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
class PolaznikControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private WebApplicationContext webApplicationContext;

    @Autowired
    private PolaznikRepositorySpringData polaznikRepository;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();
        polaznikRepository.deleteAll();
    }

    @Test
    void testGetAllPolazniks() throws Exception {
        Polaznik polaznik = new Polaznik();
        polaznik.setIme("John");
        polaznik.setPrezime("Doe");
        polaznikRepository.save(polaznik);

        mockMvc.perform(get("/api/polaznik"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].ime").value("John"));
    }

    @Test
    void testGetPolaznikById() throws Exception {
        Polaznik polaznik = new Polaznik();
        polaznik.setIme("John");
        polaznik.setPrezime("Doe");
        polaznikRepository.save(polaznik);

        mockMvc.perform(get("/api/polaznik/{id}", polaznik.getPolaznikId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.ime").value("John"));
    }

    @Test
    void testCreatePolaznik() throws Exception {
        Polaznik polaznik = new Polaznik();
        polaznik.setIme("Jane");
        polaznik.setPrezime("Doe");

        mockMvc.perform(post("/api/polaznik")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"ime\":\"Jane\",\"prezime\":\"Doe\"}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.ime").value("Jane"));
    }

    @Test
    void testUpdatePolaznik() throws Exception {
        Polaznik polaznik = new Polaznik();
        polaznik.setIme("John");
        polaznik.setPrezime("Doe");
        polaznikRepository.save(polaznik);

        mockMvc.perform(put("/api/polaznik/{id}", polaznik.getPolaznikId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"ime\":\"Johnny\",\"prezime\":\"Doe\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.ime").value("Johnny"));
    }

    @Test
    void testDeletePolaznik() throws Exception {
        Polaznik polaznik = new Polaznik();
        polaznik.setIme("John");
        polaznik.setPrezime("Doe");
        polaznikRepository.save(polaznik);

        mockMvc.perform(delete("/api/polaznik/{id}", polaznik.getPolaznikId()))
                .andExpect(status().isNoContent());
    }
}

