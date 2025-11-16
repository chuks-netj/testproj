package model.enums.InventoryEnums.InventoryManagement;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum SelectItem
{
    ITEM_A("ITEM_A"),
    ITEM_B("ITEM_B");
    private final String selectItem;
}