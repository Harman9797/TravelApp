package ca.harmandhaliwal.travel.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class Trip extends BaseEntity {

    private long customerId;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long tripId;

    @Column(name="flyer_id")
    private long flyerId;

    private String fromCity;

    private String toCity;

    private LocalDateTime tripDateTime;
}
