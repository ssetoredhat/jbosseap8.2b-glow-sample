package com.example.glow.service;

import java.util.List;
import java.util.Optional;

import com.example.glow.model.Task;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class TaskService {

    @PersistenceContext(unitName = "primary")
    EntityManager em;

    public List<Task> findAll() {
        return em.createNamedQuery("Task.findAll", Task.class).getResultList();
    }

    public Optional<Task> findById(Long id) {
        return Optional.ofNullable(em.find(Task.class, id));
    }

    @Transactional
    public Task create(Task task) {
        task.setId(null);
        em.persist(task);
        return task;
    }

    @Transactional
    public Optional<Task> update(Long id, Task input) {
        Task task = em.find(Task.class, id);
        if (task == null) {
            return Optional.empty();
        }
        task.setTitle(input.getTitle());
        task.setDone(input.isDone());
        return Optional.of(task);
    }

    @Transactional
    public boolean delete(Long id) {
        Task task = em.find(Task.class, id);
        if (task == null) {
            return false;
        }
        em.remove(task);
        return true;
    }
}
