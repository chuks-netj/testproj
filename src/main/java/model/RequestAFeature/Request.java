package model.RequestAFeature;

import Procurement.model.RequestAFeature.RequestStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "request")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Request {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String requestTitle;

    private LocalDate dateCreated;

    @Enumerated(EnumType.STRING)
    private RequestStatus status;
}
