package com.habitjournal.habitjournalapihexagonal.application.exceptions;

public class DuplicateHabitException extends RuntimeException {
    public DuplicateHabitException(String name) {
        super("El hábito '" + name + "' ya existe. No se permiten duplicados'");
    }
}
