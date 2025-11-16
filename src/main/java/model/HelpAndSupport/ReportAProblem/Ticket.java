package model.HelpAndSupport.ReportAProblem;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "ticket")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Ticket {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String ticketTitle;

    private LocalDate dateCreated;

    @Enumerated(EnumType.STRING)
    private TicketStatus status;
}
