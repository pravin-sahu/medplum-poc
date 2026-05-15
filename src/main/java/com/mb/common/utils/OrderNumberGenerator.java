package com.mb.common.utils;

import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicInteger;

@Component
public class OrderNumberGenerator {

    

    public String generate() {
        String timestamp = LocalDateTime.now()
                .format(
                        DateTimeFormatter.ofPattern(
                                "yyyyMMddHHmmss"));

        int random = ThreadLocalRandom.current()
                .nextInt(100, 999);

        return "LAB-" +
                timestamp +
                "-" +
                random;
    }
}