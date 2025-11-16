package model.entity.Inventory.Warehouse;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Terms
{
    private String paymentTerms;
    private String deliveryTerms;
    private String slaClause;
}
