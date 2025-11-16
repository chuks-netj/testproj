package model.entity.VendorManagement.InvoiceMatchingAndPayment;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "invoice_view")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class InvoiceView {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String purchaseOrderNumber;

    private String goodsReceiptNote;

    private String invoiceNumber;

    @OneToMany(mappedBy = "invoiceView", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Procurement.model.entity.Invoices.InvoiceLineItem> lineItems;

    private Double subtotal;

    private Double taxPercentage;

    private Double grandTotal;
}
