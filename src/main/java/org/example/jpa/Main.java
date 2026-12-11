package org.example.jpa;

import jakarta.persistence.*;

import java.util.Map;
import java.util.List;
import java.time.DayOfWeek;
import java.time.LocalTime;

public class Main {

    static void main() {
        try (EntityManagerFactory emf = Persistence.createEntityManagerFactory(
                "gymdb",
                Map.of("jakarta.persistence.jdbc.password",
                        System.getenv("DB_PASSWORD")))) {

            WorkoutClassRepository repository = new WorkoutClassRepository(emf);

            showAll(repository);
            showById(repository, 1);

            WorkoutClass workout = createWorkout(repository);

            updateWorkout(repository, workout);
            showByWeekday(repository, DayOfWeek.MONDAY);
            deleteWorkout(repository, workout.getId());

            showAll(repository);
        }
    }

    private static void showAll(WorkoutClassRepository repository) {
        List<WorkoutClass> workouts = repository.findAll();

        System.out.println("All workouts:");

        for (WorkoutClass w : workouts) {
            System.out.println(w.getName());
        }
    }

    private static void showById(WorkoutClassRepository repository, Integer id) {
        WorkoutClass w = repository.findById(id);

        if (w != null) {
            System.out.println(w.getName());
        } else {
            System.out.println("Workout not found");
        }
    }

    private static WorkoutClass createWorkout(WorkoutClassRepository repository) {
        WorkoutClass w = new WorkoutClass();

        w.setName("Berserker Training");
        w.setWeekday(DayOfWeek.MONDAY);
        w.setStartTime(LocalTime.of(12, 0));
        w.setMaxSpots(20);

        WorkoutClass existingWorkout = repository.findById(1);
        w.setInstructor(existingWorkout.getInstructor());

        repository.create(w);

        System.out.println("Created: " + w.getName());

        return w;
    }

    private static void updateWorkout(WorkoutClassRepository repository, WorkoutClass w) {
        w.setMaxSpots(30);

        repository.update(w);

        System.out.println("Updated max spots: " + w.getMaxSpots());
    }

    private static void showByWeekday(WorkoutClassRepository repository, DayOfWeek weekday) {
        List<WorkoutClass> workouts = repository.findByWeekday(weekday);

        System.out.println("Workouts on " + weekday + ":");

        for (WorkoutClass w : workouts) {
            System.out.println(w.getName());
        }
    }

    private static void deleteWorkout(WorkoutClassRepository repository, Integer id) {
        repository.delete(id);

        System.out.println("Deleted workout with ID: " + id);
    }
}