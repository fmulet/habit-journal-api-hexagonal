package com.habitjournal.habitjournalapihexagonal.domain;

import java.util.ArrayList;
import java.util.List;

import lombok.Data;

@Data
public class Habit {
    private String id;
    private String name;
    private List<LogEntry> logEntries = new ArrayList<>();

    public boolean hasValidName() {
        return name != null && name.trim().length() >= 5;
    }
}
