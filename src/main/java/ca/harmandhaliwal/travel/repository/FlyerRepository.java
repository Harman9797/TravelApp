package ca.harmandhaliwal.travel.repository;

import ca.harmandhaliwal.travel.entity.Flyer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface FlyerRepository extends JpaRepository<Flyer, Long> {

    Optional<Flyer> findByMobileNumber(String mobileNumber);

}
