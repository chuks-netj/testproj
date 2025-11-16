package model.enums.InventoryEnums.InventoryManagement;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum ItemType
{
    ELECTRONICS("ELECTRONICS");

    private final String itemType;
}
