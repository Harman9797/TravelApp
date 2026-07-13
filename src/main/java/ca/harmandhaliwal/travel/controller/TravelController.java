package ca.harmandhaliwal.travel.controller;

import ca.harmandhaliwal.travel.constants.FlyerConstants;
import ca.harmandhaliwal.travel.dto.FlyerDto;
import ca.harmandhaliwal.travel.dto.ResponseDto;
import ca.harmandhaliwal.travel.dto.TripDto;
import ca.harmandhaliwal.travel.dto.TripRequestDto;
import ca.harmandhaliwal.travel.service.IFlyerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Travel Controller", description = "Controller for managing travel-related operations")
@RestController
@RequestMapping(path="/api", produces = {MediaType.APPLICATION_JSON_VALUE})
@AllArgsConstructor
@Validated
public class TravelController {

    private IFlyerService iFlyerService;

    @Operation(summary = "Register a new flyer", description = "This endpoint allows you to register a new flyer with their details.")
    @ApiResponse(responseCode = "201", description = "Flyer registered successfully")
    @PostMapping("/create")
    public ResponseEntity<ResponseDto> register(@Valid @RequestBody FlyerDto flyerDto){
        iFlyerService.register(flyerDto);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(new ResponseDto(FlyerConstants.STATUS_201, FlyerConstants.MESSAGE_201));
    }

    @Operation(summary = "Create a new trip", description = "This endpoint allows you to create a new trip with the provided details.")
    @PostMapping("/trip/create")
    public ResponseEntity<ResponseDto> createTrip(@Valid @RequestBody TripRequestDto tripRequestDto){
        iFlyerService.createTrip(tripRequestDto);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(new ResponseDto(FlyerConstants.STATUS_201, FlyerConstants.MESSAGE_201));
    }

    @Operation(summary = "Fetch flyer details", description = "This endpoint allows you to fetch details of an existing flyer.")
    @GetMapping("/fetch")
    public ResponseEntity<FlyerDto> fetchFlyerDetails(@RequestParam
                               @Pattern(regexp = "^[0-9]{10}$", message = "Mobile number should be valid")
                               String mobileNumber){
        FlyerDto flyerDto = iFlyerService.fetchFlyerDetails(mobileNumber);
        return ResponseEntity.status(HttpStatus.OK).body(flyerDto);
    }

    @Operation(summary = "Update flyer details", description = "This endpoint allows you to update the details of an existing flyer.")
    @PutMapping("/update")
    public ResponseEntity<ResponseDto> updateFlyerDetails(@Valid @RequestBody FlyerDto flyerDto){
        iFlyerService.updateFlyer(flyerDto);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(new ResponseDto(FlyerConstants.STATUS_200, FlyerConstants.MESSAGE_200));
    }

    @Operation(summary = "Delete flyer", description = "This endpoint allows you to delete an existing flyer.")
    @DeleteMapping("/delete")
    public ResponseEntity<ResponseDto> deleteFlyer(@RequestParam
                           @Pattern(regexp="(^$|[0-9]{10})",message = "Mobile number must be 10 digits")
                           String mobileNumber){
        iFlyerService.deleteFlyer(mobileNumber);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(new ResponseDto(FlyerConstants.STATUS_200, FlyerConstants.MESSAGE_200));
    }
}
