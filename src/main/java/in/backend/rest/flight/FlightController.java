package in.backend.rest.flight;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FlightController {

	@GetMapping(value = "/flights", produces = { MediaType.APPLICATION_XML_VALUE, MediaType.APPLICATION_JSON_VALUE })

	public ResponseEntity<String> getAllFlights() {
		return new ResponseEntity<>("Flight list fetched successfully", HttpStatus.OK);
	}
}