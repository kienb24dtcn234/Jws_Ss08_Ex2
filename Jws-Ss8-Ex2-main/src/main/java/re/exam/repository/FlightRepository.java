package re.exam.repository;




import org.springframework.data.jpa.repository.JpaRepository;
import re.exam.entity.Flight;

import java.util.Optional;

public interface FlightRepository extends JpaRepository<Flight, Long> {

    Optional<Flight> findByFlightNumber(String flightNumber);
}