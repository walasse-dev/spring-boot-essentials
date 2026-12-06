package br.com.souza.spring_boot_essentials.database.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "physical_assessments")
@Builder
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class PhysicalAssessment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private double weight;

    @Column(nullable = false)
    private double height;

    @Column(name = "body_fat_percentage", nullable = false)
    private String bodyFatPercentage;
}
