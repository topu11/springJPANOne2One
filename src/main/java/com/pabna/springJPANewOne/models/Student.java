package com.pabna.springJPANewOne.models;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.util.Date;
@Entity
@Table
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;  // ← use lowercase 'id' for consistency

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private int rollno;

    @Column
    private String department;

    @Column
    private float marks;

    @CreationTimestamp
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "created_at", updatable = false)
    private Date createdAt;

    @UpdateTimestamp
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "updated_at")
    private Date updatedAt;

    // Relation
    @OneToOne(mappedBy = "student", cascade = CascadeType.ALL)
    private Phone phone;

    // Optional relation, no cascade
    @OneToOne(mappedBy = "student", cascade = CascadeType.ALL, optional = true)
    private Laptop laptop;

    public Laptop getLaptop() {
        return laptop;
    }

    public void setLaptop(Laptop laptop) {
        this.laptop = laptop;
    }

    public void setUpdatedAt(Date updatedAt) {
        this.updatedAt = updatedAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    public Phone getPhone() {
        return phone;
    }

    public void setPhone(Phone phone) {
        this.phone = phone;
    }
    // Getters and Setters

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getRollno() {
        return rollno;
    }

    public void setRollno(int rollno) {
        this.rollno = rollno;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public float getMarks() {
        return marks;
    }

    public void setMarks(float marks) {
        this.marks = marks;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public Date getUpdatedAt() {
        return updatedAt;
    }

    public boolean isEmpty() {
        return (this.name == null || this.name.isEmpty()) &&
                this.rollno == 0 &&
                this.marks == 0.0f;
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", rollno=" + rollno +
                ", department='" + department + '\'' +
                ", marks=" + marks +
                ", createdAt=" + createdAt +
                ", updatedAt=" + updatedAt +
                ", phone=" + phone +
                '}';
    }


    // Constructors


    public Student(Phone phone, float marks, String department, int rollno, String name, long id) {
        this.phone = phone;
        this.marks = marks;
        this.department = department;
        this.rollno = rollno;
        this.name = name;
        this.id = id;
    }

    public Student() {
        // Default constructor
    }
}
