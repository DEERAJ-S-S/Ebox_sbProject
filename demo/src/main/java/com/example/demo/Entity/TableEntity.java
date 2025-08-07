package com.example.demo.Entity;

import jakarta.persistence.*;

@Entity
@Table(name = "Students")
public class TableEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Column(name = "s_no")
    private int id;

    @Column(name = "s_name")
    private String name;

    @Column(name = "department")
    private String department;

    @Column(name = "travel")
    private String travel;

    @Column(name = "email")
    private String email;

    @Column(name = "age")
    private int age;

    @Column(name = "address")
    private String address;

    // === Getters and Setters ===

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getTravel() {
        return travel;
    }

    public void setTravel(String travel) {
        this.travel = travel;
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

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }
}






//package com.example.demo.Entity;
//
//
//import jakarta.persistence.*;
//
//@Entity
//@Table(name = "Students")
//public class TableEntity {
//    @Id
//    @GeneratedValue(strategy = GenerationType.SEQUENCE)
//    @Column(name = "s_no")
//    private int id;
//    @Column(name = "s_name")
//    private  String name;
//
//    public int getId() {
//        return id;
//    }
//
//    public void setId(int id) {
//        this.id = id;
//    }
//
//    public String getName() {
//        return name;
//    }
//
//    public void setName(String name) {
//        this.name = name;
//    }
//}
