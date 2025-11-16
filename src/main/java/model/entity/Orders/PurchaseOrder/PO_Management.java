package model.entity.Orders.PurchaseOrder;

import Procurement.model.enums.OrdersEnums.PurchaseOrder.PO_Status;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "po_management")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PO_Management {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String poNumber;

    private String vendor;

    private LocalDate issueDate;

    private Long value;

    @Enumerated(EnumType.STRING)
    private PO_Status status;
}
