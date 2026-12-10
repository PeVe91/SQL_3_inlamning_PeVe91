package org.example.jpa;

import jakarta.persistence.*;
import java.util.List;

    @Entity
    @Table(name = "instructor")
public class Instructor {


        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String name;
    private String phone;
        @OneToMany
    private List<WorkoutClass> workoutClasses;


    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }

}
