package ca.harmandhaliwal.travel.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.util.List;

@Data
@Schema(description = "Data Transfer Object for Flyer", name="Flyer")
public class FlyerDto {

    @NotEmpty(message = "Name cannot be empty")
    @Size(min=2, max=30, message = "Name must be between 2 and 30 characters")
    private String name;

    @NotEmpty(message = "Email cannot be empty")
    @Size(min=5, max=100, message = "Email must be between 5 and 100 characters")
    @Email(message = "Email should be valid")
    private String email;

    @Pattern(regexp = "^[0-9]{10}$", message = "Mobile number should be valid")
    private String mobileNumber;

    private List<TripDto> TripDto;
}
