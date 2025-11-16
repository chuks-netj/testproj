package model.entity.VendorManagement.ContractsandCompliance;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "create_contract_and_compliance")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CreateContractAndCompliance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String linkedPONumber;

    private String contractTitle;

    private String category;

    private LocalDate effectiveDate;

    private LocalDate expiryDate;

    private Integer duration;

    @Lob
    private byte[] file;
}
