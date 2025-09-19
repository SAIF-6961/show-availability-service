package available_seats_demo.availlable_seat.ENTITY;


import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;




@Entity
@Table(name = "movie_show")  // Changed name to avoid conflict
@Getter
@Setter
public class Show {
    @Id
    @Column(name = "show_id")
    private Integer showId;

    @Column(name = "movie_name")
    private String movieName;

    @ManyToOne
    @JoinColumn(name = "screen_id")
    private Screen screen;

    @Column(name = "show_date_time")
    private LocalDateTime showDateTime;
}


