package com.habitjournal.habitjournalapihexagonal.application.exceptions;

public class HabitNotFoundException extends RuntimeException {
    public HabitNotFoundException(String id) {

        super("No se encontró el habit con el id: " + id + "");
    }
}
