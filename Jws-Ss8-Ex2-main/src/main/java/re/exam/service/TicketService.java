package re.exam.service;


import re.exam.dto.BookTicketRequest;
import re.exam.entity.Ticket;

public interface TicketService {

    Ticket bookTicket(BookTicketRequest request);

    String cancelTicket(Long ticketId);
}
