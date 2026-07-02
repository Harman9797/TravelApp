package ca.harmandhaliwal.travel.controller;

import ca.harmandhaliwal.travel.constants.FlyerConstants;
import ca.harmandhaliwal.travel.dto.FlyerDto;
import ca.harmandhaliwal.travel.dto.ResponseDto;
import ca.harmandhaliwal.travel.dto.TripDto;
import ca.harmandhaliwal.travel.dto.TripRequestDto;
import ca.harmandhaliwal.travel.service.IFlyerService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path="/api", produces = {MediaType.APPLICATION_JSON_VALUE})
@AllArgsConstructor
@Validated
public class TravelController {

    private IFlyerService iFlyerService;

    @PostMapping("/create")
    public ResponseEntity<ResponseDto> register(@Valid @RequestBody FlyerDto flyerDto){
        iFlyerService.register(flyerDto);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(new ResponseDto(FlyerConstants.STATUS_201, FlyerConstants.MESSAGE_201));
    }

    @PostMapping("/trip/create")
    public ResponseEntity<ResponseDto> createTrip(@Valid @RequestBody TripRequestDto tripRequestDto){
        iFlyerService.createTrip(tripRequestDto);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(new ResponseDto(FlyerConstants.STATUS_201, FlyerConstants.MESSAGE_201));
    }

    @GetMapping("/fetch")
    public ResponseEntity<FlyerDto> fetchFlyerDetails(@RequestParam
                               @Pattern(regexp = "^[0-9]{10}$", message = "Mobile number should be valid")
                               String mobileNumber){
        FlyerDto flyerDto = iFlyerService.fetchFlyerDetails(mobileNumber);
        return ResponseEntity.status(HttpStatus.OK).body(flyerDto);
    }

    @PutMapping("/update")
    public ResponseEntity<ResponseDto> updateFlyerDetails(@Valid @RequestBody FlyerDto flyerDto){
        iFlyerService.updateFlyer(flyerDto);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(new ResponseDto(FlyerConstants.STATUS_200, FlyerConstants.MESSAGE_200));
    }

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
