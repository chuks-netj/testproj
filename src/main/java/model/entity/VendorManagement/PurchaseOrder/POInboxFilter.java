package model.entity.VendorManagement.PurchaseOrder;

import Procurement.model.enums.Vendor_PurchaseOrderenum.StatusBadge;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "po_inbox_filter")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class POInboxFilter {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String allField;

    private LocalDate issueDate;

    private String buyer;

    private Long value;

    @Enumerated(EnumType.STRING)
    private StatusBadge status;
}
