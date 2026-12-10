
package com.library;

public abstract class Person {

    private int id;
    private String name;

    public Person(int id, String name) {

        if (id <= 0 || name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Invalid person details!");
        }

        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public abstract void displayDetails();
}
