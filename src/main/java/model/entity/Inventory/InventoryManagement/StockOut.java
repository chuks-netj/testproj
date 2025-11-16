package model.entity.Inventory.InventoryManagement;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "stock_out")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class StockOut {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String quantityToAdjust;

    private String adjustmentReason;

    @Lob
    private byte[] filePath;
}
