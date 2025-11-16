package model.entity.Orders.InvoiceStatusTracking;

import Procurement.model.enums.OrdersEnums.InvoiceStatusTracking.PaymentStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "invoice_status_tracking")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class InvoiceStatusTracking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String invoiceNumber;

    private String poRef;

    private LocalDate dateCreated;

    private Long invoiceAmount;

    @Enumerated(EnumType.STRING)
    private PaymentStatus status;

    private LocalDate paymentDate;
}
