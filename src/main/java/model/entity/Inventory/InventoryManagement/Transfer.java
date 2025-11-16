package model.entity.Inventory.InventoryManagement;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.util.Date;

@Entity
@Table(name = "transfer")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Transfer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "Quantity is required")
    private Integer quantityToTransfer;

    @NotNull(message = "From location is required")
    private String fromLocation;

    @NotNull(message = "To location is required")
    private String toLocation;

    @NotNull(message = "Date is required")
    @Temporal(TemporalType.DATE)
    private Date date;

    @NotNull(message = "Transport Reference is required")
    private String transportReference;
}
