package com.example.hibernateproject.entity;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import javax.persistence.*;

@Entity
@Table(name = "PERSONS")
@Data
@NoArgsConstructor
@AllArgsConstructor
@IdClass(PersonId.class)
public class Person {

    @Id
    @Column(name = "name", nullable = false, length = 50)
    private String name;

    @Id
    @Column(name = "surname", nullable = false, length = 50)
    private String surname;

    @Id
    @Column(name = "age", nullable = false)
    private Integer age;

    @Column(name = "phone_number", length = 20)
    private String phoneNumber;

    @Column(name = "city_of_living", nullable = false, length = 100)
    private String cityOfLiving;

    // Конструктор без ID
    public Person(String name, String surname, String phoneNumber, String cityOfLiving, Integer age) {
        this.name = name;
        this.surname = surname;
        this.age = age;
        this.phoneNumber = phoneNumber;
        this.cityOfLiving = cityOfLiving;
    }
}