package com.example.test;

public class Chat {
    private String mate;
    private String message;

    public Chat(String mate, String message) {
        this.mate = mate;
        this.message = message;
    }

    public String getMate() {
        return mate;
    }

    public String getMessage() {
        return message;
    }

    @Override
    public String toString() {
        return mate + ": " + message;
    }
}
