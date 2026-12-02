package com.habitjournal.habitjournalapihexagonal.infrastructure.external.gamification.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@Builder
@NoArgsConstructor
public class HabitCompletionRequest {
    private Long userId;
    private String habitId;
}
