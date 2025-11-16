package model.entity.Inventory.InventoryManagement;

import Procurement.model.enums.InventoryEnums.InventoryManagement.InventoryStatus;
import Procurement.model.enums.InventoryEnums.InventoryManagement.ItemType;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "inventory_home")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class InventoryHome {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String itemName;

    private String stockKeepingUnit;

    private Integer quantityInStock;

    private Integer unitOfMeasurement;

    private String location;

    private String lastUpdated;

    @Enumerated(EnumType.STRING)
    private InventoryStatus inventoryStatus;

    @Enumerated(EnumType.STRING)
    private ItemType itemType;
}
