package model.entity.Orders.Requisition;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "attach_document")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AttachDocument {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Lob
    private byte[] attachment;
}
