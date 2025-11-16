package model.Settings.RolesAndpermission;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "user_summary")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RolesAndPermissions {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String role;

    private Integer usersAdded;

    private String details;
}
