package model.entity.Inventory.InventoryManagement;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "inventory_values")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class InventoryValues {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Integer totalStockValue;

    private Integer stockInLast30Days;

    private Integer stockOutLast30Days;

    private Integer expiredItems;

    private Integer lowStockAlerts;
}
