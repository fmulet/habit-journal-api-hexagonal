package com.habitjournal.habitjournalapihexagonal.domain.ports.in;

import com.habitjournal.habitjournalapihexagonal.domain.Habit;

public interface CreateHabitUseCase {
    Habit create(Habit habit);
}
