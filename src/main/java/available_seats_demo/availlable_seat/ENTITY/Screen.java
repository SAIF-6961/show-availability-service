package available_seats_demo.availlable_seat.ENTITY;


import java.util.Set;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;


@Entity
@Table(name = "Screen")
@Getter
@Setter
public class Screen {
    @Id
    @Column(name = "screen_id")
    private Integer screenId;

    @Column(name = "screen_name")
    private String screenName;

    @Column(name = "capacity")
    private Integer capacity;

    // getters and setters
}


