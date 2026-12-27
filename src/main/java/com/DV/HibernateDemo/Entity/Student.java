package com.DV.HibernateDemo.Entity;


import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
//@Table(name = "Student")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "Student name")
    private String name;

    @Column(unique = true
            ,nullable = false,
            updatable = false,
            insertable = false,
            length = 100
    )
    private String email;
    private int age;


    @Column(precision = 5,scale = 2)// up to 2 decimal place
    private BigDecimal percentage;

    private LocalDate date;

    private LocalTime createdAt;

    //enum store in database
    @Enumerated(EnumType.STRING)
    private StudentStatus status;


    @Lob   // store large data
    private String Large_data;

    // not want to participate in orm or in column use
    @Transient
    private String Display;


    @Convert(converter = BooleanToString.class)
    private boolean IsMonitor;


    @Embedded
    private Address StudentAddress;



//    collection Store

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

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
}
