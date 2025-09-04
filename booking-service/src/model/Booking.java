package model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@Entity
public class Booking {
    @Id
    //@GeneratedValue(strategy = GenerationType.IDENTITY);

    private Integer id;

    private Integer customerId;

    private LocalDateTime bookingDate;

    private String referenceNumber;

}
