package com.habitjournal.habitjournalapihexagonal.domain.ports.out;

import java.util.List;
import java.util.Optional;

import com.habitjournal.habitjournalapihexagonal.domain.Habit;

public interface HabitRepositoryPort {
    Habit save(Habit habit);

    Optional<Habit> findByName(String name);

    List<Habit> findAll();

    Optional<Habit> findById(String id);
}
