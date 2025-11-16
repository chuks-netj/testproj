package model.entity.VendorManagement.InvoiceMatchingAndPayment;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "payment_details")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PaymentHistoryViewMore {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String paymentId;

    @Column(nullable = false)
    private LocalDate timestamp;

    @Column(nullable = false)
    private String approverName;

    @Column(nullable = false)
    private Double amount;

    @Column(nullable = false)
    private String linkedPo;

    @Column(nullable = false)
    private Double totalAmount;
}
