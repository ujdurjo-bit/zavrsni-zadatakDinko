package hr.algebra.java.web.programiranje.parcijalni_ispit.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class ProgramObrazovanjaDTO {

    private int programObrazovanjaId;

    @NotBlank(message = "Naziv is mandatory")
    @Size(max = 10, message = "Naziv cannot exceed 10 characters")
    private String naziv;

    @Max(value = 100, message = "CSVET must be less than or equal to 100")
    private int csvet;
}

