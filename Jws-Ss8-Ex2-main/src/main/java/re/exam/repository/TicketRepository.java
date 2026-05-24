package re.exam.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import re.exam.entity.Ticket;

public interface TicketRepository extends JpaRepository<Ticket, Long> {
}
