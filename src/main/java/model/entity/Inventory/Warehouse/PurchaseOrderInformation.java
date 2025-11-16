package model.entity.Inventory.Warehouse;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Date;

@Getter
@AllArgsConstructor
//@Embeddable
public class PurchaseOrderInformation
{
    private String poNumber;
    private Date issuedDate;
    private String buyerInfo;
}
