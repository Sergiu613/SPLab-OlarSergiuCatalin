package com.example.bar.service;

public class NodeNotFoundException extends RuntimeException {

    public NodeNotFoundException(Long id) {
        super("Nodul cu id " + id + " nu exista");
    }
}
