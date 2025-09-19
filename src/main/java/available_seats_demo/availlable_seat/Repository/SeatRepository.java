package available_seats_demo.availlable_seat.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import available_seats_demo.availlable_seat.ENTITY.Screen;
import available_seats_demo.availlable_seat.ENTITY.Seat;


@Repository
public interface SeatRepository extends JpaRepository<Seat, Integer> {
    List<Seat> findByScreen(Screen screen);
}
