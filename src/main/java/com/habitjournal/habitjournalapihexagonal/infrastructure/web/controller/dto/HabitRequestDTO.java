package com.habitjournal.habitjournalapihexagonal.infrastructure.web.controller.dto;

import java.time.LocalDateTime;
import java.util.List;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class HabitRequestDTO {
    @NotBlank(message = "El nombre del hábito no puede estar vacío.")
    private String name;

    private List<LocalDateTime> logs;
}
