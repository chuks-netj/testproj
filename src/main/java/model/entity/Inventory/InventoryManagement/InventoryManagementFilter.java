package model.entity.Inventory.InventoryManagement;

import Procurement.model.enums.InventoryEnums.InventoryManagement.InventoryStatus;
import Procurement.model.enums.InventoryEnums.InventoryManagement.ItemCategory;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "inventory_management_filter")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class InventoryManagementFilter {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String allField;

    private String stockKeeping;

    private String quantityInStock;

    private String unitOfMeasurement;

    private String location;

    @Enumerated(EnumType.STRING)
    private ItemCategory itemcategory;

    private LocalDate lastUpdated;

    @Enumerated(EnumType.STRING)
    private InventoryStatus inventoryStatus;
}
