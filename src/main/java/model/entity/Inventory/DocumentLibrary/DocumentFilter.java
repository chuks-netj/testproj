package model.entity.Inventory.DocumentLibrary;

import Procurement.model.enums.InventoryEnums.DocumentLibrary.FileType;
import Procurement.model.enums.InventoryEnums.DocumentLibrary.Tags;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "document_filter")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DocumentFilter {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fileName;

    private String dateCreated;

    @Enumerated(EnumType.STRING)
    private FileType fileType;

    @Enumerated(EnumType.STRING)
    private Tags tags;

    private String uploadedBy;
}
