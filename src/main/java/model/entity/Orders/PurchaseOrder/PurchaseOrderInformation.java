package model.entity.Orders.PurchaseOrder;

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

    private String purchaseNumber;

    private String vendor;

    private LocalDate expectedDeliveryDate;
}
