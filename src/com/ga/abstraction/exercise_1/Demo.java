package com.ga.abstraction.exercise_1;

public class Demo {
    public static void main(String[] args) {

        School school = new School();

        System.out.println("School Information:");
        System.out.println("Campus: " + school.campusName + "\n");

        System.out.println("Classrooms:");
        for (ClassRoom cr : school.classRooms) {
            System.out.println("\nClass Name: " + cr.className);
            System.out.println("Teacher: " + cr.teacher.firstName + " " + cr.teacher.lastName);
            System.out.println("Students:");

            for (Student s : cr.studentList) {
                System.out.println(" - " + s.firstName + " " + s.lastName + " (Grade: " + s.currentGrade + ")");
            }
        }

        System.out.println("\nDepartments:");
        for (Department d : school.departments) {
            System.out.println(d);
        }

        FinanceDepartment finance = (FinanceDepartment) school.departments.get(0);
        System.out.println("\nFinance Annual Budget: " + finance.calculateAnnualBudget());
        finance.approveExpense(5_000_000);
        finance.approveExpense(600_000_000);
        System.out.println("Remaining Budget: " + finance.calculateAnnualBudget() + "\n");

        System.out.println("Teachers Demonstrating Teaching:");
        Teacher t = school.classRooms.get(0).teacher;
        t.teach("Combat Strategy");

        System.out.println("\nStudents:");
        Student s = new Student("Armin", "Arlert", 98);
        school.classRooms.get(1).studentList.add(s);
        s.learn();
        System.out.println(s);


    }
}