package com.habitjournal.habitjournalapihexagonal.infrastructure.external.gamification;

import org.springframework.stereotype.Component;

import com.habitjournal.habitjournalapihexagonal.domain.ports.out.GamificationPort;
import com.habitjournal.habitjournalapihexagonal.infrastructure.external.gamification.dto.GamificationFeignClient;
import com.habitjournal.habitjournalapihexagonal.infrastructure.external.gamification.dto.HabitCompletionRequest;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class GamificationAdapter implements GamificationPort {

    private final GamificationFeignClient feignClient;

    @Override
    public void notifyHabitCreation(Long userId, String habitId) {
        HabitCompletionRequest request = HabitCompletionRequest.builder()
                .userId(userId)
                .habitId(habitId)
                .build();
        try {
            feignClient.notifyHabitCompletion(request);
            System.out.println("Notificación enviada a Gamification para el hábito: " + habitId);
        } catch (Exception e) {
            System.err.println("Error al notificar a Gamification: " + e.getMessage());
        }

    }

}
