package model.enums.OrdersEnums.InvoiceStatusTracking;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum Status
{
    SUBMITTED("SUBMITTED"),
    APPROVED("APPROVED"),
    REJECTED("REJECTED"),
    PAID("PAID");

    private final String status;
}
