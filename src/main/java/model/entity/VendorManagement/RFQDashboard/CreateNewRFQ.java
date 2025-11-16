package model.entity.VendorManagement.RFQDashboard;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "create_new_rfq")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CreateNewRFQ {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String itemName;

    private Integer unitPrice;

    private String proposedDeliveryNote;

    private String additionalComments;

    @Lob
    private byte[] supportingDocuments;
}
