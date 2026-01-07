package in.backend.rest.user;

import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    @GetMapping("/users")
    public ResponseEntity<String> getUsers() {
        return new ResponseEntity<>("User list fetched successfully", HttpStatus.OK);
    }
}
