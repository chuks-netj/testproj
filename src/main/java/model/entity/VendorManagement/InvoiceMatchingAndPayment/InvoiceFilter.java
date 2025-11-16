package model.entity.VendorManagement.InvoiceMatchingAndPayment;

import Procurement.model.enums.STATUS;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "invoice_filter")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class InvoiceFilter {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String allField;

    private String invoiceNumber;

    private String vendorName;

    private Double amount;

    private String linkedPo;

    private LocalDate submissionDate;

    @Enumerated(EnumType.STRING)
    private STATUS status;
}
