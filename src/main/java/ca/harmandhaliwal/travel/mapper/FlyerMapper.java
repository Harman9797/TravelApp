package ca.harmandhaliwal.travel.mapper;

import ca.harmandhaliwal.travel.dto.FlyerDto;
import ca.harmandhaliwal.travel.entity.Flyer;

public class FlyerMapper {

    public static FlyerDto mapToFlyerDto(Flyer flyer, FlyerDto flyerDto){
        flyerDto.setEmail(flyer.getEmail());
        flyerDto.setName(flyer.getName());
        flyerDto.setMobileNumber(flyer.getMobileNumber());
        return flyerDto;
    }

    public static Flyer mapToFlyer(FlyerDto flyerDto, Flyer flyer){
        flyer.setEmail(flyerDto.getEmail());
        flyer.setName(flyerDto.getName());
        flyer.setMobileNumber(flyerDto.getMobileNumber());
        return flyer;
    }
}
