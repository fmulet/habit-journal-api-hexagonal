package com.habitjournal.habitjournalapihexagonal.application;

import java.util.List;

import com.habitjournal.habitjournalapihexagonal.application.exceptions.DuplicateHabitException;
import com.habitjournal.habitjournalapihexagonal.application.exceptions.HabitNotFoundException;
import com.habitjournal.habitjournalapihexagonal.domain.Habit;
import com.habitjournal.habitjournalapihexagonal.domain.ports.in.CreateHabitUseCase;
import com.habitjournal.habitjournalapihexagonal.domain.ports.in.RetrieveHabitsUseCase;
import com.habitjournal.habitjournalapihexagonal.domain.ports.out.GamificationPort;
import com.habitjournal.habitjournalapihexagonal.domain.ports.out.HabitRepositoryPort;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class HabitService implements CreateHabitUseCase, RetrieveHabitsUseCase {

    private final HabitRepositoryPort habitRepositoryPort;
    private final GamificationPort gamificationPort;

    @Override
    public Habit create(Habit habit) {
        habitRepositoryPort.findByName(habit.getName()).ifPresent(existing -> {
            throw new DuplicateHabitException(habit.getName());
        });
        if (!habit.hasValidName()) {
            throw new IllegalArgumentException("El nombre del hábito no cumple con las reglas de negocio.");
        }
        Habit savedHabit = habitRepositoryPort.save(habit);
        gamificationPort.notifyHabitCreation(1L, savedHabit.getId());
        return savedHabit;
    }

    @Override
    public List<Habit> getAll() {
        return habitRepositoryPort.findAll();
    }

    @Override
    public Habit getById(String id) {
        return habitRepositoryPort.findById(id)
                .orElseThrow(() -> new HabitNotFoundException(id));
    }
}
