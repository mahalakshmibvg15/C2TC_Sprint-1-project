package com.tnsif.placementservice.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "placement")  // ✅ Ensures Hibernate maps to correct DB table
public class Placement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // ✅ Auto-generate ID safely
    private Integer id; // ✅ Use Integer (not int) to handle null before saving

    private String name;
    private String college;
    private String qualification;
    private Integer year; // ✅ Use wrapper type to avoid primitive issues

    // ✅ Default constructor (required by JPA)
    public Placement() {}

    // ✅ Parameterized constructor (optional)
    public Placement(String name, String college, String qualification, Integer year) {
        this.name = name;
        this.college = college;
        this.qualification = qualification;
        this.year = year;
    }

    // ✅ Getters and Setters
    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public String getCollege() {
        return college;
    }
    public void setCollege(String college) {
        this.college = college;
    }

    public String getQualification() {
        return qualification;
    }
    public void setQualification(String qualification) {
        this.qualification = qualification;
    }

    public Integer getYear() {
        return year;
    }
    public void setYear(Integer year) {
        this.year = year;
    }

    // ✅ toString() for debugging/logs
    @Override
    public String toString() {
        return "Placement [id=" + id + ", name=" + name + ", college=" + college +
               ", qualification=" + qualification + ", year=" + year + "]";
    }
}
