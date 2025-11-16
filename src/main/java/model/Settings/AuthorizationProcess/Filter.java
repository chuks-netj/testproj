package model.Settings.AuthorizationProcess;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Filter
{
    private String employeeName;       // Filter by employee name
    private LocalDate startDate;       // Filter for approvals created after this date
    private LocalDate endDate;         // Filter for approvals created before this date
    private String department;         // Filter by department
    private String approvalModule;     // Filter by approval module
    private String approvalType;
}
