package br.com.souza.spring_boot_essentials.controller;

import br.com.souza.spring_boot_essentials.database.model.Exercise;
import br.com.souza.spring_boot_essentials.dto.ExerciseDto;
import br.com.souza.spring_boot_essentials.service.ExerciseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/exercises")
@RequiredArgsConstructor
@Validated
public class ExerciseController {

    private final ExerciseService exerciseService;

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<Exercise> findAll() {
        return exerciseService.findAll();
    }

    @GetMapping("/grupos/{muscleGroup}")
    @ResponseStatus(HttpStatus.OK)
    public List<Exercise> findByMuscleGroup(@PathVariable String muscleGroup) {
        return exerciseService.findByMuscleGroup(muscleGroup);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void save(@Valid @RequestBody ExerciseDto exerciseDto) {
        exerciseService.save(exerciseDto);
    }
}
