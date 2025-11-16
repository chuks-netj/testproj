package model.entity.Orders.PurchaseOrder;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "po_management_filter")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PO_ManagementFilter {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String allField;

    private String poNumber;

    private String vendor;

    private LocalDate issueDate;

    private Long value;
}
