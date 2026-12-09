package br.com.souza.spring_boot_essentials.database.repository;

import br.com.souza.spring_boot_essentials.database.model.Exercise;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.NativeQuery;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ExerciseRepository extends JpaRepository<Exercise, Long> {
    // Fazem a mesma coisa de formas diferentes.

    List<Exercise> findByMuscleGroup(String muscleGroup);

    // Estamos fazendo referência à classe Java.
    @Query(value = """
        SELECT e
        FROM Exercise e
        WHERE UPPER(e.muscleGroup) = UPPER(:muscleGroup)
    """)
    List<Exercise> findByMuscleGroupJpql(@Param("muscleGroup") String muscleGroup);

    // Estamos fazendo referência à entidade do banco de dados.
    @NativeQuery(value = """
        SELECT e.*
        FROM exercises e
        WHERE UPPER(e.muscle_group) = UPPER(:muscleGroup)
    """)
    List<Exercise> findByMuscleGroupNative(@Param("muscleGroup") String muscleGroup);

}
