package com.example.crudSpringBootDemo.dto;

import jakarta.validation.constraints.*;

public class StudentReqDTO {
    public static String getEmail;
    public static int getRoll;
    public static String getSubject;
    @NotBlank(message = "name is required")
    private static String name;
    @NotNull(message = "age is must bi less than 2 charecter and more than 12 charecter")
    @Min(value = 18)
    @Size(min = 2 , max = 12)

    private static int age;
    @Email
    private static String email;
    @NotEmpty
    private static int rollNo;
    @NotBlank
    private String subject;

    public static String getName() {
        return name;
    }

    public static int getRoll() {
        return rollNo;
    }

    public void setName(String name) {
        this.name = name;
    }

    public static int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public static String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getRollNo() {
        return rollNo;
    }

    public void setRollNo(int rollNo) {
        this.rollNo = rollNo;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }
}
