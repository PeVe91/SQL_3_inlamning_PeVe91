package org.example.jpa;

import jakarta.persistence.*;
import java.util.Map;

public class Main {

    static void main() {
        try (EntityManagerFactory emf = Persistence.createEntityManagerFactory(
                "gymdb",
                Map.of("jakarta.persistence.jdbc.password",
                        System.getenv("DB_PASSWORD")))) {

            WorkoutClassRepository repository = new WorkoutClassRepository(emf);


        }
    }

    

}