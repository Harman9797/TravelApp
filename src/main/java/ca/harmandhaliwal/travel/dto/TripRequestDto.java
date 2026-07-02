package ca.harmandhaliwal.travel.dto;

import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class TripRequestDto extends TripDto {

    @Pattern(regexp = "^[0-9]{10}$", message = "Mobile number should be valid")
    private String mobileNumber;
}
