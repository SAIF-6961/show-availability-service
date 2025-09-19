package available_seats_demo.availlable_seat.ENTITY;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "Seat")
@Getter
@Setter
public class Seat {
    @Id
    @Column(name = "seat_id")
    private int seatId;

    @ManyToOne
    @JoinColumn(name = "screen_id")
    private Screen screen;

    @Column(name = "seat_number")
    private String seatNumber;

    @Column(name = "seat_type")
    private String seatType;

    // Getters and Setters
}
