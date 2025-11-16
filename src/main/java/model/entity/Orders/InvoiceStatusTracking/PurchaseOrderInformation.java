package model.entity.Orders.InvoiceStatusTracking;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "purchase_order_information")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PurchaseOrderInformation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String poNumber;

    private LocalDate issueDate;

    private String buyerInfo;
}
