package ca.harmandhaliwal.travel.service.Impl;

import ca.harmandhaliwal.travel.constants.FlyerConstants;
import ca.harmandhaliwal.travel.dto.FlyerDto;
import ca.harmandhaliwal.travel.dto.TripDto;
import ca.harmandhaliwal.travel.dto.TripRequestDto;
import ca.harmandhaliwal.travel.entity.Flyer;
import ca.harmandhaliwal.travel.entity.Trip;
import ca.harmandhaliwal.travel.exception.FlyerAlreadyExistsException;
import ca.harmandhaliwal.travel.exception.ResourceNotFoundException;
import ca.harmandhaliwal.travel.mapper.FlyerMapper;
import ca.harmandhaliwal.travel.mapper.TripMapper;
import ca.harmandhaliwal.travel.repository.FlyerRepository;
import ca.harmandhaliwal.travel.repository.TripRepository;
import ca.harmandhaliwal.travel.service.IFlyerService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.lang.module.ResolutionException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class FlyerServiceImpl implements IFlyerService {

    private FlyerRepository flyerRepository;
    private TripRepository tripRepository;

    /**
     * @param flyerDto
     */
    @Override
    public void register(FlyerDto flyerDto) {
        Flyer flyer = FlyerMapper.mapToFlyer(flyerDto, new Flyer());
        Optional<Flyer> optionalFlyer = flyerRepository.findByMobileNumber(flyer.getMobileNumber());
        if(optionalFlyer.isPresent())
            throw new FlyerAlreadyExistsException("Flyer already registered with given mobile number "
                    + flyer.getMobileNumber());

        Flyer savedFlyer = flyerRepository.save(flyer);
        tripRepository.save(createNewTrip(savedFlyer, FlyerConstants.CITY_1, FlyerConstants.CITY_3));
    }

    private Trip createNewTrip(Flyer flyer, String city1, String city2){
        Trip trip = new Trip();
        trip.setFlyerId(flyer.getFlyerId());
        trip.setFromCity(city1);
        trip.setToCity(city2);
        trip.setTripDateTime(LocalDateTime.now().plusDays(1));
        return trip;
    }

    @Override
    public void createTrip(TripRequestDto tripRequestDto) {
        Flyer flyer = flyerRepository.findByMobileNumber(tripRequestDto.getMobileNumber()).orElseThrow(
                () -> new ResourceNotFoundException("Flyer", "mobileNumber", tripRequestDto.getMobileNumber())
        );
        Trip trip = createNewTrip(flyer, tripRequestDto.getFromCity(), tripRequestDto.getToCity());
        tripRepository.save(trip);
    }

    @Override
    public FlyerDto fetchFlyerDetails(String mobileNumber) {
        Flyer flyer = flyerRepository.findByMobileNumber(mobileNumber).orElseThrow(
                () -> new ResourceNotFoundException("Flyer", "mobileNumber", mobileNumber)
        );

        List<Trip> trips = tripRepository.findByFlyerId(flyer.getFlyerId());
        if(trips.isEmpty())
            throw new ResourceNotFoundException("Trip", "flyerID", Long.toString(flyer.getFlyerId()));


        FlyerDto flyerDto = FlyerMapper.mapToFlyerDto(flyer, new FlyerDto());
        List<TripDto> tripDtos = trips.stream()
                .map(t -> TripMapper.mapToTripDto(t, new TripDto()))
                .collect(Collectors.toList());
        flyerDto.setTripDto(tripDtos);
        return flyerDto;
    }

    @Override
    public boolean updateFlyer(FlyerDto flyerDto) {
        Flyer flyer = flyerRepository.findByMobileNumber(flyerDto.getMobileNumber()).orElseThrow(
                () -> new ResourceNotFoundException("Flyer", "mobileNumber", flyerDto.getMobileNumber())
        );

        FlyerMapper.mapToFlyer(flyerDto, flyer);
        flyerRepository.save(flyer);
        return true;
    }

    @Override
    public boolean deleteFlyer(String mobileNumber) {
        Flyer flyer = flyerRepository.findByMobileNumber(mobileNumber).orElseThrow(
                () -> new ResourceNotFoundException("Flyer", "mobileNumber", mobileNumber)
        );
        List<Trip> trips = tripRepository.findByFlyerId(flyer.getFlyerId());
        if(!trips.isEmpty()){
            tripRepository.deleteAll(trips);
            flyerRepository.delete(flyer);
            return true;
        }
        return false;
    }


}
