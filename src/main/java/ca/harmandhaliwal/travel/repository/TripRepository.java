package ca.harmandhaliwal.travel.repository;

import ca.harmandhaliwal.travel.entity.Flyer;
import ca.harmandhaliwal.travel.entity.Trip;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface TripRepository extends JpaRepository<Trip, Long> {

    List<Trip> findByFlyerId(long flyerId);
}
