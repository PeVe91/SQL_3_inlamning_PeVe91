package org.example.jpa;

import jakarta.persistence.*;
import java.util.List;

@Entity

public class Instructor {

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    @Id
    private Integer id;
    private String name;
    private String phone;
    private List<WorkoutClass> workoutClasses;

}
