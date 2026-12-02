package com.habitjournal.habitjournalapihexagonal;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class HabitJournalApiHexagonalApplication {

    public static void main(String[] args) {
        SpringApplication.run(HabitJournalApiHexagonalApplication.class, args);
    }

}
