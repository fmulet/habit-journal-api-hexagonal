package com.habitjournal.habitjournalapihexagonal.infrastructure.web.controller.dto;

import java.time.LocalDateTime;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class HabitResponseDTO {
    private String id;
    private String name;
    private List<LocalDateTime> logs;
}
