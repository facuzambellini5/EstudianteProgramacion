package com.EstudianteProgramacion.EstudianteProgramacion.dtos;


public class SubjectDto {

    private String name;
    private String description;
    private Long idCourse;

    public SubjectDto() {
    }

    public SubjectDto(String name, String description, Long idCourse) {
        this.name = name;
        this.description = description;
        this.idCourse = idCourse;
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

    public Long getIdCourse() {
        return idCourse;
    }

    public void setIdCourse(Long idCourse) {
        this.idCourse = idCourse;
    }

}
