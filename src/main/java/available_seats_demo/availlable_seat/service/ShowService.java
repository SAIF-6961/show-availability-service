package available_seats_demo.availlable_seat.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import available_seats_demo.availlable_seat.DTO.SeatTypeBreakdownDTO;
import available_seats_demo.availlable_seat.DTO.ShowAvailabilityDTO;
import available_seats_demo.availlable_seat.ENTITY.BookingSeat;
import available_seats_demo.availlable_seat.ENTITY.Screen;
import available_seats_demo.availlable_seat.ENTITY.Seat;
import available_seats_demo.availlable_seat.ENTITY.Show;
import available_seats_demo.availlable_seat.Repository.BookingSeatRepository;
import available_seats_demo.availlable_seat.Repository.SeatRepository;
import available_seats_demo.availlable_seat.Repository.ShowRepository;



@Service
public class ShowService {

    @Autowired
    private ShowRepository showRepository;

    @Autowired
    private SeatRepository seatRepository;

    @Autowired
    private BookingSeatRepository bookingSeatRepository;

    public ShowAvailabilityDTO getShowAvailability(Integer showId) {
        Show show = showRepository.findById(showId)
                .orElseThrow(() -> new RuntimeException("Show not found"));

        Screen screen = show.getScreen();
        List<Seat> allSeats = seatRepository.findByScreen(screen);
        List<BookingSeat> bookedSeatsList = bookingSeatRepository.findConfirmedByShowId(showId);

        Map<String, List<Seat>> seatTypeMap = allSeats.stream()
                .collect(Collectors.groupingBy(Seat::getSeatType));

        Set<Integer> bookedSeatIds = bookedSeatsList.stream()
                .map(bs -> bs.getSeat().getSeatId())
                .collect(Collectors.toSet());

        int totalSeats = allSeats.size();
        int bookedSeats = bookedSeatIds.size();
        int availableSeats = totalSeats - bookedSeats;

        Map<String, SeatTypeBreakdownDTO> breakdown = new HashMap<>();

        for (Map.Entry<String, List<Seat>> entry : seatTypeMap.entrySet()) {
            String type = entry.getKey().toUpperCase();
            List<Seat> seatsOfType = entry.getValue();

            int total = seatsOfType.size();
            int booked = (int) seatsOfType.stream()
                    .filter(seat -> bookedSeatIds.contains(seat.getSeatId()))
                    .count();
            int available = total - booked;

            breakdown.put(type, new SeatTypeBreakdownDTO(total, booked, available));
        }

        ShowAvailabilityDTO dto = new ShowAvailabilityDTO();
        dto.setShowId(show.getShowId());
        dto.setShowName(show.getMovieName());
        dto.setScreenName(screen.getScreenName());
        dto.setTotalSeats(totalSeats);
        dto.setBookedSeats(bookedSeats);
        dto.setAvailableSeats(availableSeats);
        dto.setSeatBreakdown(breakdown);

        return dto;
    }
}
