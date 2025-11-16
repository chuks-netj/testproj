package model.enums.InventoryEnums.InventoryManagement;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum AdjustmentReason
{
    CUSTOM("CUSTOM"),
    DAMAGED("DAMAGED"),
    LOST("LOST"),
    RETURN("RETURN");

    private final String adjustmentReason;

}
