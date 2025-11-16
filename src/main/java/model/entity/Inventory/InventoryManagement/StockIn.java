package model.entity.Inventory.InventoryManagement;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Lob;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class StockIn
{
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;
    private String quantityToAdjust;
    private String  adjustmentReason;

    @Lob
    private byte[] filePath;


}
