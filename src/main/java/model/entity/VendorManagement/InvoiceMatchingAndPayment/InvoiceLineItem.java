package model.entity.VendorManagement.InvoiceMatchingAndPayment;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "invoice_line_item")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class InvoiceLineItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String itemName;

    private Integer quantity;

    private Double unitPrice;

    private Double totalPrice;

    @ManyToOne
    @JoinColumn(name = "invoice_view_id")
    private Procurement.model.entity.Invoices.InvoiceView invoiceView;
}
