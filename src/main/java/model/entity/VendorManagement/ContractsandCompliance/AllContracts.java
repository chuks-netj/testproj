package model.entity.VendorManagement.ContractsandCompliance;

import Procurement.model.enums.VendorManagementEnum.ContractsAndCompliance.CurrentPhase;
import Procurement.model.enums.VendorManagementEnum.ContractsAndCompliance.SLAStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "all_contracts")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AllContracts {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String contactTitle;

    private String vendor;

    private String linkedPos;

    private LocalDate startDate;

    private LocalDate endDate;

    @Enumerated(EnumType.STRING)
    private SLAStatus slastatus;

    @Enumerated(EnumType.STRING)
    private CurrentPhase currentPhase;
}
