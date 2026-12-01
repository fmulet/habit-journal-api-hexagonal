package com.habitjournal.habitjournalapihexagonal.domain.ports.in;

import java.util.List;

import com.habitjournal.habitjournalapihexagonal.domain.Habit;

public interface RetrieveHabitsUseCase {
    List<Habit> getAll();

    Habit getById(String id);
}
