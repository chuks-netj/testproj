package model.entity.VendorManagement.VendorRegistration;

import Procurement.model.enums.VendorManagementEnum.VendorRegistration.BusinessType;
import Procurement.model.enums.VendorManagementEnum.VendorRegistration.IndustryCategory;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "company_information")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CompanyInformation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String companyName;

    private String rcNumber;

    private String taxIdentificationNumber;

    private Integer phoneNumber;

    private String companyEmail;

    private String companyAddress;

    @Enumerated(EnumType.STRING)
    private BusinessType businessType;

    @Enumerated(EnumType.STRING)
    private IndustryCategory industryCategory;
}
