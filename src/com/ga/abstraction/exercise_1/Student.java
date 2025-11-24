package com.ga.abstraction.exercise_1;

public class Student extends Person implements StudentRole {

    public double currentGrade;

    public Student(String firstName, String lastName) {
        super(firstName, lastName);
    }

    public Student(String firstName, String lastName, double currentGrade) {
        super(firstName, lastName);
        this.currentGrade = currentGrade;
    }

    public void learn() {
        System.out.println("Student is learning advanced combat.");
    }

    @Override
    public String toString() {
        return "Student{" +
                "currentGrade=" + currentGrade +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                '}';
    }
}
