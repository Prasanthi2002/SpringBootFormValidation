package com.example.formvalidation.model;

import jakarta.validation.constraints.*;
import java.time.LocalDate;

public class Customer {

    @Size(min = 2, max = 30, message = "{customer.name.size}")
    private String name;

    @NotBlank(message = "{customer.email.required}")
    @Email(message = "{customer.email.invalid}")
    private String email;

    @Min(value = 1, message = "{customer.age.min}")
    private int age;

    @NotBlank(message = "{customer.gender.required}")
    private String gender;

    @NotNull(message = "{customer.birthday.required}")
    private LocalDate birthday;

    @Pattern(regexp = "^(\\d{10}|\\d{3}-\\d{3}-\\d{4} x\\d+)$", message = "{customer.phone.invalid}")
    private String phone;

    // Constructors
    public Customer() {}

    public Customer(String name, String email, int age, String gender, LocalDate birthday, String phone) {
        this.name = name;
        this.email = email;
        this.age = age;
        this.gender = gender;
        this.birthday = birthday;
        this.phone = phone;
    }

    // Getters and Setters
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

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public LocalDate getBirthday() {
        return birthday;
    }

    public void setBirthday(LocalDate birthday) {
        this.birthday = birthday;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
}