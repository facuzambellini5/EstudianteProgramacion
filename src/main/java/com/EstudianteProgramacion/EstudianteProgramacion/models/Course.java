package com.EstudianteProgramacion.EstudianteProgramacion.models;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.List;

@Entity
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idCourse;

    private String name;
    private String modality;
    private LocalDate endDate;


    @OneToMany(mappedBy = "course")
    List<Subject> subjects;

    public Course() {
    }

    public Course(Long idCourse, String name, String modality, LocalDate endDate, List<Subject> subjects) {
        this.idCourse = idCourse;
        this.name = name;
        this.modality = modality;
        this.endDate = endDate;
        this.subjects = subjects;
    }

    public Long getIdCourse() {
        return idCourse;
    }

    public void setIdCourse(Long idCourse) {
        this.idCourse = idCourse;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getModality() {
        return modality;
    }

    public void setModality(String modality) {
        this.modality = modality;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public List<Subject> getSubjects() {
        return subjects;
    }

    public void setSubjects(List<Subject> subjects) {
        this.subjects = subjects;
    }
}
