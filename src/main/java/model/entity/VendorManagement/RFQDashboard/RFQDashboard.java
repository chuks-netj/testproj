package model.entity.VendorManagement.RFQDashboard;

import Procurement.model.enums.VendorManagementEnum.RFQDashboard.RFQStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "rfq_dashboard")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RFQDashboard {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String rfqTicketNumber;

    private LocalDate dateCreated;

    private String companyName;

    private String descriptionOrTitle;

    private LocalDate expectedDeliveryDate;

    @Enumerated(EnumType.STRING)
    private RFQStatus status;
}
