package br.com.souza.spring_boot_essentials.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Builder
public class ExerciseDto {

    @NotBlank
    private String name;
    @NotBlank
    private String muscleGroup;
}
