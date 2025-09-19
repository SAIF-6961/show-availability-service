package available_seats_demo.availlable_seat.Cntroller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import available_seats_demo.availlable_seat.DTO.ShowAvailabilityDTO;
import available_seats_demo.availlable_seat.service.ShowService;


@RestController
@RequestMapping("/api/shows")
public class ShowController {

   

    @Autowired
    private ShowService showService;

    @GetMapping("/{showId}/availability")
    public ResponseEntity<ShowAvailabilityDTO> getAvailability(@PathVariable Integer showId) {
        ShowAvailabilityDTO dto = showService.getShowAvailability(showId);
        return ResponseEntity.ok(dto);
    }
    @GetMapping("/test")
    public String test() {
        return "API is working!";
    }

}

