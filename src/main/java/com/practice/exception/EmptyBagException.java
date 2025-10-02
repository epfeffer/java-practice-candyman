package com.practice.exception;

public class EmptyBagException extends IllegalStateException {
    public EmptyBagException() {
        super("CandyMan's bag is empty");
    }
}
