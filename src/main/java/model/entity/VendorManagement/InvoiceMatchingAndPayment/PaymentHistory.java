package model.entity.VendorManagement.InvoiceMatchingAndPayment;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "payment_history")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PaymentHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String paymentId;

    private LocalDate timeStamp;

    private String approverName;

    private Double amount;

    private String linkedPo;
}
