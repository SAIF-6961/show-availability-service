package available_seats_demo.availlable_seat.DTO;

import java.util.Map;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
	public class SeatTypeBreakdownDTO {
	    private int total;
	    private int booked;
	    private int available;

	    public SeatTypeBreakdownDTO(int total, int booked, int available) {
	        this.total = total;
	        this.booked = booked;
	        this.available = available;
	    }

	    // Getters and Setters
	}


