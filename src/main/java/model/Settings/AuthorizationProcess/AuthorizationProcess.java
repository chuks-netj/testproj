package model.Settings.AuthorizationProcess;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "employee_approval")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AuthorizationProcess {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String employeeName;

    @Column(nullable = false)
    private LocalDate dateCreated;

    @Column(nullable = false)
    private String department;

    @Column(nullable = false)
    private String approvalModule; // Can store multiple modules as comma-separated values

    @Column(nullable = false)
    private String approvalType;
}