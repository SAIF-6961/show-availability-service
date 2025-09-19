package available_seats_demo.availlable_seat.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import available_seats_demo.availlable_seat.ENTITY.BookingSeat;



@Repository
public interface BookingSeatRepository extends JpaRepository<BookingSeat, Integer> {
    @Query("SELECT bs FROM BookingSeat bs WHERE bs.booking.show.showId = :showId AND bs.booking.bookingStatus = 'CONFIRMED'")
    List<BookingSeat> findConfirmedByShowId(@Param("showId") Integer showId);
}
