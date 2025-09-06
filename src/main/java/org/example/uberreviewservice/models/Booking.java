package org.example.uberreviewservice.models;

import jakarta.persistence.*;
import lombok.*;

import java.util.Date;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Booking extends BaseModel {

    @OneToOne(cascade = CascadeType.PERSIST, fetch = FetchType.EAGER)          // cascade type persist is actually kind of to handle the creation of dependnt data automatically
    private Review review;                      // we used composition here like has relationship with one to one mapping

    @Enumerated(value = EnumType.STRING)                     // it is used to map enum in sb either as type string or nnumber
    private BookingStatus bookingStatus;

    @Temporal(value = TemporalType.TIMESTAMP)
    private Date startTime;

    @Temporal(value = TemporalType.TIMESTAMP)
    private Date endTime;

    private Long totalDistance;

    @ManyToOne
    Driver driver;

    @ManyToOne
    Passenger passenger;


}
