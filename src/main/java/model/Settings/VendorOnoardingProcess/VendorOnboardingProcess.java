package model.Settings.VendorOnoardingProcess;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "system_setting")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class VendorOnboardingProcess {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String settingType;

    private String settingValue;
}
