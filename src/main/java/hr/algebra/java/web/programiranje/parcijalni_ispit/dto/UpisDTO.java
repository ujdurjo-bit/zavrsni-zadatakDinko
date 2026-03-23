package hr.algebra.java.web.programiranje.parcijalni_ispit.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UpisDTO {

    private int upisId;

    @NotNull(message = "ProgramObrazovanjaId is mandatory")
    private int idProgramObrazovanja;

    @NotNull(message = "PolaznikId is mandatory")
    private int idPolaznik;
}

