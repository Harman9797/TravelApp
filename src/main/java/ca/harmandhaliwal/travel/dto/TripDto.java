package ca.harmandhaliwal.travel.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Schema(description = "Data Transfer Object for Trip", name="Trip")
public class TripDto {

    @NotEmpty(message = "From city cannot be empty")
    private String fromCity;

    @NotEmpty(message = "To city cannot be empty")
    private String toCity;

    private LocalDateTime tripDateTime;
}
