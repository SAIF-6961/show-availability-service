package available_seats_demo.availlable_seat.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import available_seats_demo.availlable_seat.ENTITY.Show;




@Repository
public interface ShowRepository extends JpaRepository<Show, Integer> {
	
}
