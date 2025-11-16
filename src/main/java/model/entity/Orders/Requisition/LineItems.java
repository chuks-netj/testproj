package model.entity.Orders.Requisition;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "line_items")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class LineItems {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String lineItemId;

    private String category;

    private Integer quantity;

    private String note;
}
