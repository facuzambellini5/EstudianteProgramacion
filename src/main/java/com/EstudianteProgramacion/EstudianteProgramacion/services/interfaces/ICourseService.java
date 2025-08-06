package com.EstudianteProgramacion.EstudianteProgramacion.services.interfaces;

import com.EstudianteProgramacion.EstudianteProgramacion.dtos.CourseDto;
import com.EstudianteProgramacion.EstudianteProgramacion.models.Course;

import java.util.List;

public interface ICourseService {

    List<Course> getCourses();

    Course getCourseById(Long idSubject);

    String saveCourse(CourseDto courseDto);

    String editCourse(Long idCourse, CourseDto courseDto);

    String deleteById(Long idCourse);
}
