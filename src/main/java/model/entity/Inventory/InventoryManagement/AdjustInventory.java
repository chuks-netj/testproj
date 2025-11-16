package model.entity.Inventory.InventoryManagement;

import Procurement.model.enums.InventoryEnums.InventoryManagement.AdjustmentReason;
import Procurement.model.enums.InventoryEnums.InventoryManagement.AdjustmentType;
import Procurement.model.enums.InventoryEnums.InventoryManagement.SelectItem;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
@AllArgsConstructor
//@Entity
public class AdjustInventory
{
    @Enumerated(EnumType.STRING)
    private SelectItem selectItem;

    @Enumerated(EnumType.STRING)
    private AdjustmentType adjustmentType;

    private Integer quantityToAdjust;

    @Enumerated(EnumType.STRING)
    private AdjustmentReason adjustmentReason;

    private Transfer transfer;
    private StockIn stockIn;
    private StockOut stockOut;
}
