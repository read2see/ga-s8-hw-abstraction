package com.ga.abstraction.exercise_1;

public abstract class Department {

    private String name;
    private int staffCount;

    public Department(String name, int staffCount) {
        this.name = name;
        this.staffCount = staffCount;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getStaffCount() {
        return staffCount;
    }

    public void setStaffCount(int staffCount) {
        this.staffCount = staffCount;
    }

    @Override
    public String toString() {
        return "Department{" +
                "name='" + name + '\'' +
                ", staffCount=" + staffCount +
                '}';
    }
}
