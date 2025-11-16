package model.Settings.VendorQuestionSetup;

import Procurement.model.Settings.QuestionType;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

import java.time.LocalDate;

public class Filter
{
    private Long id;

    private String questionText;

    private LocalDate dateCreated;

    @Enumerated(EnumType.STRING)
    private QuestionType questionType;

    private String sectionName;
}
