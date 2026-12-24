
package org.example;

public abstract class Person {

    private String name;
    private int age;

    public Person(String name, int age) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name is required.");
        }

        if (age <= 0 || age > 120) {
            throw new IllegalArgumentException("Invalid age.");
        }

        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public abstract String getRole();
}
