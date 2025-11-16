package model.enums.InventoryEnums.InventoryManagement;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum InventoryStatus
{
    IN_STOCK("IN_STOCK"),
    LOW_STOCK("OUT_OF_STOCK"),
    LOW("LOW");

    private final String status;
}
