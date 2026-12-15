package com.studentapi.model;
import jakarta.persistence.*;
@Entity
@Table(name="courses")
public class Course {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false, length=100, unique=true) private String code;
 @Column(nullable=false, length=100) private String title;
 public Long getId(){return id;}
 public String getCode(){return code;}
 public void setCode(String value){this.code=value;}
 public String getTitle(){return title;}
 public void setTitle(String value){this.title=value;}
}
