package org.example.uberreviewservice.models;

import jakarta.persistence.*;
import jakarta.transaction.Transactional;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.util.Date;

@Entity
@Getter
@Setter                         // lombok library provides to handle the getter and setter automatically
@Builder                                                // lombok provides hassle free to use builder design pattern
@NoArgsConstructor           // to fix Using @Builder for JPA entities without defined no-argument constructor breaks JPA specification
@AllArgsConstructor                   // lombok @Builder needs a proper constructor for this class, so to fix this we use
@Table(name = "booking_review")                                     // this give name to table on DB context
//@Inheritance(strategy = InheritanceType.SINGLE_TABLE)          // this allows for the child class of this parent class to inherit the property and display in single table
//@Inheritance(strategy = InheritanceType.TABLE_PER_CLASS)      // this creates separate table for parent and child classes
@Inheritance(strategy = InheritanceType.JOINED)              // this also creates separate table but make join based on primary key, no redundancy i,e no same column
public class Review extends BaseModel{

    @Column(nullable = false)
    private String content;

    @Column(nullable = false)
    private Double rating;

    @Override
    public String toString() {
        return "Review" + " "  + this.content + " " + this.createdAt;
    }
}
