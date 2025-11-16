package model.entity.VendorManagement.RFQDashboard;

import Procurement.model.enums.VendorManagementEnum.RFQDashboard.StatusTag;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "rfq_filter")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RFQFilter {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String allField;

    private String rfqTicketNumber;

    private LocalDate dateCreated;

    private String companyName;

    private String descriptionOrTitle;

    private LocalDate expectedDeliveryDate;

    @Enumerated(EnumType.STRING)
    private StatusTag status;
}
