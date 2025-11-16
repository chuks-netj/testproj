package model.RequestAFeature;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "feature_request")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RequestNewFeature {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String subject;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String description;

    @Column(nullable = false)
    private String featureReference;
}
