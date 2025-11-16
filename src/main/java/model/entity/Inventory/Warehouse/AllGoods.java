package model.entity.Inventory.Warehouse;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class AllGoods
{

    private String po_number;
    private String vendor;
    private String deliveryDate;
    private String status;
}
