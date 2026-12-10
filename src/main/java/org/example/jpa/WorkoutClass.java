package org.example.jpa;

import jakarta.persistence.*;
import java.time.DayOfWeek;
import java.time.LocalTime;

    @Entity
    @Table(name = "workout_class")
public class WorkoutClass {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String name;
        @Enumerated(EnumType.STRING)
    private DayOfWeek weekday;
        @Column(name = "start_time")
    private LocalTime startTime;
        @Column(name = "max_spots")
    private int maxSpots;

        @ManyToOne
        @JoinColumn(name = "instructor_id", referencedColumnName = "id")
    private Instructor instructor;

    public Instructor getInstructor() {
        return instructor;
    }
    public void setInstructor(Instructor instructor) {
        this.instructor = instructor;
    }
    public Integer getId() {
            return id;
        }
    public void setId(Integer id) {
            this.id = id;
        }
}
