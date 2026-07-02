package ca.harmandhaliwal.travel.mapper;

import ca.harmandhaliwal.travel.dto.TripDto;
import ca.harmandhaliwal.travel.entity.Trip;

public class TripMapper {

    public static TripDto mapToTripDto(Trip trip, TripDto tripDto){
        tripDto.setFromCity(trip.getFromCity());
        tripDto.setToCity((trip.getToCity()));
        tripDto.setTripDateTime(trip.getTripDateTime());
        return tripDto;
    }

    public static Trip mapToTrip(TripDto tripDto, Trip trip){
        trip.setFromCity(tripDto.getFromCity());
        trip.setToCity((tripDto.getToCity()));
        trip.setTripDateTime(tripDto.getTripDateTime());
        return trip;
    }
}
