package org.example.model;

import java.util.ArrayList;

public class Student {
    private final int id;
    private final String name;
    private final String email;

    public Student(int id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    @Override
    public String toString() {
        return "id=" + id + ", name='" + name + "', email='" + email;
    }
}
