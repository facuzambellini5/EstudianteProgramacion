package com.EstudianteProgramacion.EstudianteProgramacion.dtos;


import java.time.LocalDate;

public class CourseDto {

    private String name;
    private String modality;
    private LocalDate endDate;

    public CourseDto() {
    }

    public CourseDto(String name, String modality, LocalDate endDate) {
        this.name = name;
        this.modality = modality;
        this.endDate = endDate;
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
}
