package com.example.CRUD.dto;

import jakarta.validation.constraints.*;

public class CreateStudentRequestDto {
    @NotBlank(message = "Name cannot be null/empty/blank")
    @Size(min=2,max=50,message = "Name must be between 2 to 50 characters")
    private String name;

    @Email(message="email must be valid")
    @NotBlank(message = "email must not be blank")
    private String email;

    @Min(value=18,message="student must be atleast 18")
    @NotNull(message = "age cannot be empty")
    private Integer age;

    @NotNull(message="roll no must not be null")
    private Integer rollno;

    @NotBlank(message = "subject is required")
    private String subject;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int getRollno() {
        return rollno;
    }

    public void setRollno(int rollno) {
        this.rollno = rollno;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }
}
