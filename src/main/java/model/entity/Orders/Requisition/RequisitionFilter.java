package model.entity.Orders.Requisition;

import Procurement.model.enums.OrdersEnums.Requisition.ApprovalStatus;
import Procurement.model.enums.OrdersEnums.Requisition.Group;
import Procurement.model.enums.OrdersEnums.Requisition.PriorityLevel;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "requisition_filter")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RequisitionFilter {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String requisitionTitle;

    private LocalDate dateCreated;

    @Enumerated(EnumType.STRING)
    private Group group;

    private String ticketNumber;

    private String itemList;

    private LocalDate expectedDeliveryDate;

    @Enumerated(EnumType.STRING)
    private PriorityLevel level;

    @Enumerated(EnumType.STRING)
    private ApprovalStatus status;
}
