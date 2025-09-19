package available_seats_demo.availlable_seat.DTO;

import java.util.Map;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ShowAvailabilityDTO {
    private Integer showId;
    private String showName;
    private String screenName;
    private int totalSeats;
    private int bookedSeats;
    private int availableSeats;

    private Map<String, SeatTypeBreakdownDTO> seatBreakdown;

    

    // getters and setters
}
