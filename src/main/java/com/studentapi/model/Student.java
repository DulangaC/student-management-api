package com.studentapi.model;
import jakarta.persistence.*;
@Entity
@Table(name="students")
public class Student {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false, length=100) private String name;
 @Column(nullable=false, length=160, unique=true) private String email;
 @ManyToMany
 @JoinTable(name="enrollments", joinColumns=@JoinColumn(name="student_id"), inverseJoinColumns=@JoinColumn(name="course_id"))
 private java.util.Set<Course> courses = new java.util.LinkedHashSet<>();
 public java.util.Set<Course> getCourses(){return courses;}
 public Long getId(){return id;}
 public String getName(){return name;}
 public void setName(String value){this.name=value;}
 public String getEmail(){return email;}
 public void setEmail(String value){this.email=value;}
}
