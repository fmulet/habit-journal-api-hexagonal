package com.habitjournal.habitjournalapihexagonal.common;

import java.util.UUID;

public class IdGenerator {
    public static String nextId() {
        return UUID.randomUUID().toString();
    }
}
