package model.entity.Inventory.Warehouse;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class DeliveryInformation
{
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;
    private String address;
    private String expectedDeliveryDate;
    private String instructions;
}
