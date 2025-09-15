package com.pabna.springJPANewOne.models;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.util.Date;
@Entity
@Table
public class Phone {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(nullable = false)
    private String phone_number;

    @Column(nullable = false)
    private String department;

    @Column(nullable = false)
    private String brand;

    @CreationTimestamp
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "created_at", updatable = false)
    private Date createdAt;

    @UpdateTimestamp
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "updated_at")
    private Date updatedAt;

    @OneToOne
    @JoinColumn(name = "student_id")
    private Student student;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getPhone_number() {
        return phone_number;
    }

    public void setPhone_number(String phone_number) {
        this.phone_number = phone_number;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    @Override
    public String toString() {
        return "Phone{" +
                "id=" + id +
                ", phone_number='" + phone_number + '\'' +
                ", department='" + department + '\'' +
                ", brand='" + brand + '\'' +
                ", createdAt=" + createdAt +
                ", updatedAt=" + updatedAt +
                ", student=" + student +
                '}';
    }

    public Phone(long id, Student student, String phone_number, String department, String brand) {
        this.id = id;
        this.student = student;
        this.phone_number = phone_number;
        this.department = department;
        this.brand = brand;
    }

    public Phone() {
        // Default constructor
    }

}
