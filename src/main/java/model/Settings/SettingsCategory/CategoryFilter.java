package model.Settings.SettingsCategory;

import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CategoryFilter {

    private String title;        // Filter by category title
    private LocalDate startDate; // Filter for categories created after this date
    private LocalDate endDate;   // Filter for categories created before this date
}
