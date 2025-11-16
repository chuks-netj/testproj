package model.entity.Orders.PurchaseOrder;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "delivery_information")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DeliveryInformation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String address;

    private String expectedDeliveryDate;

    private String instructions;
}
