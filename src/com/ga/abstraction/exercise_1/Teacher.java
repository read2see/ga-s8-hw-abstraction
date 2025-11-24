package com.ga.abstraction.exercise_1;

public class Teacher extends FullTimeInstructor implements TeacherRole {

    public double salaryRate;

    public Teacher(String firstName, String lastName) {
        super(firstName, lastName);
    }

    public void teach(String subject) {
        System.out.println(firstName + " " + lastName + " teaches " + subject);
    }

    @Override
    public String toString() {
        return "Teacher{" +
                "salaryRate=" + salaryRate +
                ", lastName='" + lastName + '\'' +
                ", firstName='" + firstName + '\'' +
                '}';
    }
}
