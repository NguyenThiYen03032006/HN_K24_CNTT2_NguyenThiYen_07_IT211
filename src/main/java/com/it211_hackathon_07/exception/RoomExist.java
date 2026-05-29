package com.it211_hackathon_07.exception;

public class RoomExist extends RuntimeException {
    public RoomExist(String message) {
        super(message);
    }
}

