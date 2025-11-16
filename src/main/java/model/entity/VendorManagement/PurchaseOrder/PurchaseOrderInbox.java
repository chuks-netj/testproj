package model.entity.VendorManagement.PurchaseOrder;

import Procurement.model.enums.Vendor_PurchaseOrderenum.StatusBadge;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "purchase_order_inbox")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PurchaseOrderInbox {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String poNumber;

    private LocalDate issueDate;

    private Long value;

    @Enumerated(EnumType.STRING)
    private StatusBadge status;
}
