-- Uppgift 1

DROP DATABASE IF EXISTS gymdb;
CREATE DATABASE gymdb;
USE gymdb;

create table instructor (
id int auto_increment,
name varchar(255) not null,
phone varchar(10) not null,
primary key (id)
);

create table workout_class (
id int auto_increment,
name varchar(255) not null,
weekday enum(
'MONDAY',
'TUESDAY',
'WEDNESDAY',
'THURSDAY',
'FRIDAY',
'SATURDAY',
'SUNDAY'
) not null,
start_time time not null,
max_spots int not null,
instructor_id int not null,
primary key (id),
foreign key (instructor_id) references instructor (id),
check (max_spots > 0)
);

-- Uppgift 2

insert into instructor (name, phone)
values
('Worgen Druid', '0700000000'),
('Human Paladin', '0701111111');

insert into workout_class (name, weekday, start_time, max_spots, instructor_id)
values
('Bear Form Strength', 'MONDAY', '09:00:00', 15, 1),
('Cat Form Cardio', 'MONDAY', '14:30:00', 20, 1),
('Moonkin Yoga', 'WEDNESDAY', '10:00:00', 12, 1),
('Travel Form Endurance', 'FRIDAY', '16:00:00', 25, 1);

-- Uppgift 3

select *
from workout_class
where weekday = 'MONDAY'
order by start_time;

select workout_class.name as workout, instructor.name as instructor
from workout_class
join instructor on workout_class.instructor_id = instructor.id;

select count(workout_class.id) as classes, instructor.name
from instructor
left join workout_class on instructor.id = workout_class.instructor_id
group by instructor.id;

select count(workout_class.id) as classes, instructor.name
from instructor
left join workout_class on instructor.id = workout_class.instructor_id
group by instructor.id
having count(workout_class.id) = 0;

--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

1,Bear Form Strength,MONDAY,09:00:00,15,1
2,Cat Form Cardio,MONDAY,14:30:00,20,1


Bear Form Strength,Worgen Druid
Cat Form Cardio,Worgen Druid
Moonkin Yoga,Worgen Druid
Travel Form Endurance,Worgen Druid


4,Worgen Druid
0,Human Paladin

0,Human Paladin

--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

package org.example.jpa;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

    @Entity
    @Table(name = "instructor")
public class Instructor {


        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String name;
    private String phone;
        @OneToMany(mappedBy = "instructor")
    private List<WorkoutClass> workoutClasses = new ArrayList<>();


    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }

}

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
    public String getName() {
            return name;
        }
    public void setName(String name) {
            this.name = name;
        }
    public DayOfWeek getWeekday() {
            return weekday;
        }
    public void setWeekday(DayOfWeek weekday) {
            this.weekday = weekday;
        }
    public LocalTime getStartTime() {
            return startTime;
        }
    public void setStartTime(LocalTime startTime) {
            this.startTime = startTime;
        }
    public int getMaxSpots() {
            return maxSpots;
        }
    public void setMaxSpots(int maxSpots) {
            this.maxSpots = maxSpots;
        }
    }

package org.example.jpa;

import jakarta.persistence.*;

import java.time.DayOfWeek;
import java.util.List;

public class WorkoutClassRepository {

    private final EntityManagerFactory emf;

    public WorkoutClassRepository(EntityManagerFactory emf) {
        this.emf = emf;
    }

    public WorkoutClass findById(Integer id) {
        try (EntityManager em = emf.createEntityManager()) {
            return em.find(WorkoutClass.class, id);
        }
    }

    public List<WorkoutClass> findAll() {
        try (EntityManager em = emf.createEntityManager()) {
            List<WorkoutClass> list = em.createQuery(
                            "SELECT w FROM WorkoutClass w", WorkoutClass.class)
                    .getResultList();
            return list;
        }
    }

    public void create(WorkoutClass w) {
        try (EntityManager em = emf.createEntityManager()) {
            EntityTransaction tx = em.getTransaction();
            try {
                tx.begin();
                em.persist(w);
                tx.commit();
            } catch (RuntimeException e) {
                if (tx.isActive()) {
                    tx.rollback();
                }
                throw e;
            }
        }
    }

    public void update(WorkoutClass w) {
        try (EntityManager em = emf.createEntityManager()) {
            EntityTransaction tx = em.getTransaction();
            try {
                tx.begin();
                em.merge(w);
                tx.commit();
            } catch (RuntimeException e) {
                if (tx.isActive()) {
                    tx.rollback();
                }
                throw e;
            }
        }
    }

    public void delete(Integer id) {
        try (EntityManager em = emf.createEntityManager()) {
            EntityTransaction tx = em.getTransaction();
            try {
                tx.begin();
                WorkoutClass w = em.find(WorkoutClass.class, id);

                if (w != null) {
                    em.remove(w);
                }
                tx.commit();
            } catch (RuntimeException e) {
                if (tx.isActive()) {
                    tx.rollback();
                }
                throw e;
            }
        }
    }

    public List<WorkoutClass> findByWeekday(DayOfWeek weekday) {
        try (EntityManager em = emf.createEntityManager()) {
            List<WorkoutClass> list = em.createQuery(
                            "SELECT w FROM WorkoutClass w WHERE w.weekday = :day",
                            WorkoutClass.class)
                    .setParameter("day", weekday)
                    .getResultList();
            return list;
        }
    }
}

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