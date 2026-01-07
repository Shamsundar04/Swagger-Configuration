package in.backend.rest;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import in.backend.request.PasseengerInfo;
import in.backend.response.TicketInfo;

@RestController
public class AirIndiaRestController {
	@PostMapping("/bookFlightTicket")
	public ResponseEntity<TicketInfo> bookTicket(@RequestBody PasseengerInfo pinfo) {

		TicketInfo ticket = new TicketInfo();

		ticket.setName(pinfo.getFName() + " " + pinfo.getLName());
		ticket.setFrom(pinfo.getFrom());
		ticket.setTo(pinfo.getTo());
		ticket.setFlightId(pinfo.getFlightId());
		ticket.setJourneyDate(pinfo.getJourneyDate());
		ticket.setTicketStatus("CONFIRMED");
		ticket.setTicketPrice("4500.00 INR");
		System.out.println(ticket);
		return new ResponseEntity<>(ticket, HttpStatus.CREATED);
	}
}
