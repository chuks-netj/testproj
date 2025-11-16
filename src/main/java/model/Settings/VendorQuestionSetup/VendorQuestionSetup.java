package model.Settings.VendorQuestionSetup;

import Procurement.model.Settings.QuestionType;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "question")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class VendorQuestionSetup {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String questionText;

    private LocalDate dateCreated;

    @Enumerated(EnumType.STRING)
    private QuestionType questionType;

    private String sectionName;
}
