package available_seats_demo.availlable_seat.ENTITY;
import java.time.LocalDateTime;
import java.util.Set;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
@Entity
@Table(name = "Booking")
@Getter
@Setter
public class Booking {
    @Id
    @Column(name = "booking_id")
    private Integer bookingId;

    @Column(name = "user_id")
    private Integer userId;

    @ManyToOne
    @JoinColumn(name = "show_id")
    private Show show;

    @Column(name = "booking_status")
    private String bookingStatus;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    // getters and setters
}


