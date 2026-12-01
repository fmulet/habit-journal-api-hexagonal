package com.habitjournal.habitjournalapihexagonal.infrastructure.persistence.jpa.entity;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.annotations.UuidGenerator;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "habits")
public class HabitEntity {
    @Id
    @UuidGenerator
    private String id;
    private String name;

    @OneToMany(mappedBy = "habit", cascade = CascadeType.ALL, orphanRemoval = true)
    List<LogEntryEntity> logEntries = new ArrayList<>();
}
