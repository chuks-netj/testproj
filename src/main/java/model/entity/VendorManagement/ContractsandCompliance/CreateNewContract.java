package model.entity.VendorManagement.ContractsandCompliance;

import Procurement.model.enums.VendorManagementEnum.ContractsAndCompliance.Category;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "create_new_contract")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CreateNewContract {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String linkedPONumber;

    private String contractTitle;

    @Enumerated(EnumType.STRING)
    private Category category;

    private LocalDate effectiveDate;

    private LocalDate expiryDate;

    @Lob
    private byte[] file;
}
