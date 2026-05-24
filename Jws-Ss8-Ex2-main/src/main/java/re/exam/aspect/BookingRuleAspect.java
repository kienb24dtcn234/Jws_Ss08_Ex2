package re.exam.aspect;

import lombok.RequiredArgsConstructor;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;
import re.exam.entity.Flight;
import re.exam.entity.Ticket;
import re.exam.repository.FlightRepository;
import re.exam.repository.TicketRepository;

import java.time.Duration;
import java.time.LocalDateTime;

@Aspect
@Component
@RequiredArgsConstructor
public class BookingRuleAspect {

    private final TicketRepository ticketRepository;
    private final FlightRepository flightRepository;

    @Before("execution(* re.exam.service.impl.TicketServiceImpl.cancelTicket(..))")
    public void checkCancelRule(JoinPoint joinPoint) {

        Long ticketId = (Long) joinPoint.getArgs()[0];

        Ticket ticket = ticketRepository.findById(ticketId)
                .orElseThrow(() ->
                        new RuntimeException("Không tìm thấy vé"));

        Flight flight = flightRepository.findById(ticket.getFlightId())
                .orElseThrow(() ->
                        new RuntimeException("Không tìm thấy chuyến bay"));

        long hours = Duration.between(
                LocalDateTime.now(),
                flight.getDepartureTime()
        ).toHours();

        if (hours < 24) {
            throw new RuntimeException(
                    "Không thể hủy vé trước giờ bay dưới 24h");
        }
    }
}