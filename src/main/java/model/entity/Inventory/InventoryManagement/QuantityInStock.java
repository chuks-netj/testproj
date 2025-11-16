package model.entity.Inventory.InventoryManagement;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "quantity_in_stock")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class QuantityInStock {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Integer quantity;
}
