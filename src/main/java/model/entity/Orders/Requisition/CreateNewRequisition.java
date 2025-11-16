package model.entity.Orders.Requisition;

import Procurement.model.enums.OrdersEnums.Requisition.Group;
import Procurement.model.enums.OrdersEnums.Requisition.PriorityFlag;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "create_new_requisition")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CreateNewRequisition {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String requisitionTitle;

    @Enumerated(EnumType.STRING)
    private Group group;

    private String department;

    private String requesterName;

    private LocalDate expectedDeliveryDate;

    private String deliveryLocation;

    @Enumerated(EnumType.STRING)
    private PriorityFlag flag;

    private String category;

    private String requisitionPurpose;
}
