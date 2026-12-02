package com.scet;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
public class StudentEntity {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    // TODO: Add @NotBlank on name and @Min(0) on marks
    private String name;
    private int marks;
    public StudentEntity() {}
    public Long getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getMarks() { return marks; }
    public void setMarks(int marks) { this.marks = marks; }
}
