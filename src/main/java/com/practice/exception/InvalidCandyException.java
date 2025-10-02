package com.practice.exception;

public class InvalidCandyException extends IllegalArgumentException {
    public InvalidCandyException() {
        super("Candy must be green or red");
    }
}
