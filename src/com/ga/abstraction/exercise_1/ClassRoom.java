package com.ga.abstraction.exercise_1;

import java.util.ArrayList;

public class ClassRoom {

    public String className;
    public ArrayList<Student> studentList;
    public Teacher teacher;

    ClassRoom(String className, Teacher teacher) {
        this.className = className;
        this.teacher = teacher;
        studentList = new ArrayList<>();
    }

    public ArrayList<Student> getStudentList() {
        return studentList;
    }

    @Override
    public String toString() {
        return "ClassRoom{" +
                "className='" + className + '\'' +
                ", studentList=" + studentList +
                ", teacher=" + teacher +
                '}';
    }

}
