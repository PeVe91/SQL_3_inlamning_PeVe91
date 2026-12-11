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
