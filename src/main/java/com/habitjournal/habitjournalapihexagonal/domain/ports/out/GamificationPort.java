package com.habitjournal.habitjournalapihexagonal.domain.ports.out;

public interface GamificationPort {
    void notifyHabitCreation(Long userId, String habitId);
}
