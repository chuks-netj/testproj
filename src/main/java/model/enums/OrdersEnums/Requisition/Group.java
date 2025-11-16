package model.enums.OrdersEnums.Requisition;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum Group
{
    COMPANY("COMPANY"),
    DEPARTMENTS("DEPARTMENTS"),
    EMPLOYEES("EMPLOYEES");

    private final String group;
}
