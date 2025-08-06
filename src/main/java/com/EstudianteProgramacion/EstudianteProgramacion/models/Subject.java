package com.EstudianteProgramacion.EstudianteProgramacion.models;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

@Entity
public class Subject {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idSubject;

    private String name;
    private String description;

    @ManyToOne
    @JoinColumn(name = "id_course")
    @JsonIgnore
    private Course course;

    public Subject() {
    }

    public Subject(Long idSubject, String name, String description, Course course) {
        this.idSubject = idSubject;
        this.name = name;
        this.description = description;
        this.course = course;
    }

    public Long getIdSubject() {
        return idSubject;
    }

    public void setIdSubject(Long idSubject) {
        this.idSubject = idSubject;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Course getCourse() {
        return course;
    }

    public void setCourse(Course course) {
        this.course = course;
    }
}