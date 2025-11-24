package com.ga.abstraction.exercise_1;

import java.util.ArrayList;
import java.util.List;

public class School {

    public String campusName;
    public ClassRoom classRoom;
    public List<ClassRoom> classRooms;
    public List<Department> departments;


    public School() {
        campusName = "Corps School";
        classRoom = new ClassRoom("Main", new Teacher("Erwin", "Smith"));
        classRooms = new ArrayList<>();
        initializeClassRooms();
        initializeDepartments();
    }

    private void initializeClassRooms() {
        classRooms.add(classRoom);
        classRooms.addAll(List.of(
                new ClassRoom("Survey Corps", new Teacher("Levi", "Ackerman")),
                new ClassRoom("Garrison Regiment", new Teacher("Dot", "Pixis")),
                new ClassRoom("Military Police", new Teacher("Nile", "Dok"))
        ));

        classRooms.get(1).studentList.addAll(List.of(
                new Student("Eren","Yeager",98),
                new Student("Mikasa","Ackerman",98),
                new Student("Sasha","Blouse",98)
        ));

        classRooms.get(2).studentList.addAll(List.of(
                new Student("Hannes","Smith",97),
                new Student("Rico","Brzenska",97),
                new Student("Ian","Dietrich",97)
        ));

        classRooms.get(3).studentList.addAll(List.of(
                new Student("Annie","Leonhart",96),
                new Student("Hitch","Dreyse",96),
                new Student("Marlo","Freudenberg",96)
        ));
    }

    private void initializeDepartments() {
        departments = new ArrayList<>(List.of(
                new FinanceDepartment("Finance", 5, 100_000_000)
            )
        );
    }

}
