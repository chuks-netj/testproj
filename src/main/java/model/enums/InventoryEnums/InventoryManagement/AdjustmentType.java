package model.enums.InventoryEnums.InventoryManagement;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum AdjustmentType
{
    TRANSFER("TRANSFER"),
    STOCK_IN("STOCK_IN"),
    STOCK_OUT("STOCK_OUT");

    private final String adjustmentType;
}
