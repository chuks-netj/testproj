package model.enums.InventoryEnums.Warehouse;

import lombok.AllArgsConstructor;
import lombok.Getter;


@Getter
@AllArgsConstructor
public enum WarehouseStatus
{
    PENDING("PENDING"),
    REJECTED("REJECTED"),
    PARTIAL("PARTIAL"),
    RECEIVED("RECEIVED");

    private final String warehouseStatus;
}