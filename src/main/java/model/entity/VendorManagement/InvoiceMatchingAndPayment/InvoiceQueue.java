package model.entity.VendorManagement.InvoiceMatchingAndPayment;

import Procurement.model.enums.STATUS;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "invoice_queue")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class InvoiceQueue {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String invoiceNumber;

    private String vendorName;

    private Double amount;

    private String linkedPo;

    private LocalDate submissionDate;

    @Enumerated(EnumType.STRING)
    private STATUS status;
}
