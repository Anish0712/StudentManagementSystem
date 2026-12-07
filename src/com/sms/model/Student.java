
package com.sms.model;

public class Student {

    private int id;
    private String name;
    private int age;
    private String gender;
    private String email;
    private String course;
    private String phone;

    public Student(int id, String name, int age,
                   String gender, String email,
                   String course, String phone) {

        this.id = id;
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.email = email;
        this.course = course;
        this.phone = phone;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getGender() {
        return gender;
    }

    public String getEmail() {
        return email;
    }

    public String getCourse() {
        return course;
    }

    public String getPhone() {
        return phone;
    }
}
