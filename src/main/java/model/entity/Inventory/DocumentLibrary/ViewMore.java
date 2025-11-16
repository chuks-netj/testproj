package model.entity.Inventory.DocumentLibrary;

import Procurement.model.enums.InventoryEnums.DocumentLibrary.FileType;
import Procurement.model.enums.InventoryEnums.DocumentLibrary.Tags;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "view_more")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ViewMore {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fileName;

    private String dateCreated;

    private String uploadedBy;

    @Enumerated(EnumType.STRING)
    private FileType fileType;

    @Enumerated(EnumType.STRING)
    private Tags tags;
}
