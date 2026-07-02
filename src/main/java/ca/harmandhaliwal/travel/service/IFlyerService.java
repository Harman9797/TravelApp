package ca.harmandhaliwal.travel.service;

import ca.harmandhaliwal.travel.dto.FlyerDto;
import ca.harmandhaliwal.travel.dto.TripDto;
import ca.harmandhaliwal.travel.dto.TripRequestDto;

public interface IFlyerService {

    /**
     * @param FlyerDto - flyerDto Object
     */
    void register(FlyerDto flyerDto);

    FlyerDto fetchFlyerDetails(String mobileNumber);

    boolean updateFlyer(FlyerDto flyerDto);

    void createTrip(TripRequestDto tripRequestDto);

    boolean deleteFlyer(String mobileNumber);
}
