package model.entity.Inventory.Warehouse;

import Procurement.model.enums.InventoryEnums.Warehouse.WarehouseStatus;

import java.time.LocalDate;

public class WarehouseFilter
{
    private String PO_Number;
    private String vendor;
    private LocalDate deliveryDueDate;
    private WarehouseStatus status;
}
