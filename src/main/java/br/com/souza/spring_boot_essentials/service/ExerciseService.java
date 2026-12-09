package br.com.souza.spring_boot_essentials.service;

import br.com.souza.spring_boot_essentials.database.model.Exercise;
import br.com.souza.spring_boot_essentials.database.repository.ExerciseRepository;
import br.com.souza.spring_boot_essentials.dto.ExerciseDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ExerciseService {

    private final ExerciseRepository exerciseRepository;

    public List<Exercise> findAll() {
        return exerciseRepository.findAll();
    }

    public List<Exercise> findByMuscleGroup(String muscleGroup) {
        return exerciseRepository.findByMuscleGroup(muscleGroup);
    }

    public void save(ExerciseDto exerciseDto) {
        exerciseRepository.save(Exercise.builder()
                        .name(exerciseDto.getName())
                        .muscleGroup(exerciseDto.getMuscleGroup())
                .build());
    }
}
