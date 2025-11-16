package model.Settings.AuthorizationProcess;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "authorization_selection")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CreateNew {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String approvalModule;   // Selected approval module

    private String approvalType;     // Selected approval type

    private String employeeName;     // Selected employee
}
