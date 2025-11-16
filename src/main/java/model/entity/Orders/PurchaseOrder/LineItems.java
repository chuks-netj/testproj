package model.entity.Orders.PurchaseOrder;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "line_items")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class LineItems {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String itemName;

    private String quantity;

    private Long unitPrice;

    private Long totalPrice;
}
