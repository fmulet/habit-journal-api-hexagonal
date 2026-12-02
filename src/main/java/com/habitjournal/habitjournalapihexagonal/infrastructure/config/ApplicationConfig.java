package com.habitjournal.habitjournalapihexagonal.infrastructure.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.habitjournal.habitjournalapihexagonal.application.HabitService;
import com.habitjournal.habitjournalapihexagonal.domain.ports.in.CreateHabitUseCase;
import com.habitjournal.habitjournalapihexagonal.domain.ports.in.RetrieveHabitsUseCase;
import com.habitjournal.habitjournalapihexagonal.domain.ports.out.GamificationPort;
import com.habitjournal.habitjournalapihexagonal.domain.ports.out.HabitRepositoryPort;
import com.habitjournal.habitjournalapihexagonal.infrastructure.persistence.mongo.HabitMongoAdapter;

@Configuration
public class ApplicationConfig {
    /*
     * @Bean
     * public HabitRepositoryPort habitRepositoryPort(HabitJpaAdapter
     * habitJpaAdapter) {
     * return habitJpaAdapter;
     * }
     */

    @Bean
    public HabitRepositoryPort habitRepositoryPort(HabitMongoAdapter habitMongoAdapter) {
        return habitMongoAdapter;
    }

    @Bean
    public CreateHabitUseCase createHabitUseCase(HabitRepositoryPort habitRepositoryPort,
            GamificationPort gamificationPort) {
        return new HabitService(habitRepositoryPort, gamificationPort);
    }

    @Bean
    public RetrieveHabitsUseCase retrieveHabitsUseCase(HabitRepositoryPort habitRepositoryPort,
            GamificationPort gamificationPort) {
        return new HabitService(habitRepositoryPort, gamificationPort);
    }
}
