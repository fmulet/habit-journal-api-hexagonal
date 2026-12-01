package com.habitjournal.habitjournalapihexagonal.infrastructure.persistence.jpa.entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.UuidGenerator;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "log_entries")
public class LogEntryEntity {
    @Id
    @UuidGenerator
    private String id;

    private LocalDateTime entryDate;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "habit_id")
    private HabitEntity habit;
}
