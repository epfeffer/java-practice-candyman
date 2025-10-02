package com.practice;

import lombok.AllArgsConstructor;
import lombok.Value;

@AllArgsConstructor
@Value
public class CandyStick {
    int size;
    Color color;

    enum Color {
        RED,
        GREEN,
    }
}
