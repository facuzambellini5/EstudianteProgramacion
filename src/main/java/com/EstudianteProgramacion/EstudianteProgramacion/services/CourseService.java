package com.EstudianteProgramacion.EstudianteProgramacion.services;

import com.EstudianteProgramacion.EstudianteProgramacion.dtos.CourseDto;
import com.EstudianteProgramacion.EstudianteProgramacion.models.Course;
import com.EstudianteProgramacion.EstudianteProgramacion.repositories.ICourseRepository;
import com.EstudianteProgramacion.EstudianteProgramacion.services.interfaces.ICourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService implements ICourseService {

  @Autowired private ICourseRepository courseRepo;

  @Override
  public List<Course> getCourses() {
    return courseRepo.findAll();
  }

  @Override
  public Course getCourseById(Long idCourse) {
    return courseRepo.findById(idCourse).orElse(null);
  }

  @Override
  public String saveCourse(CourseDto courseDto) {

    Course course = new Course();
    course.setName(courseDto.getName());
    course.setModality(courseDto.getModality());
    course.setEndDate(courseDto.getEndDate());

    try {
      courseRepo.save(course);
      return "Curso guardado correctamente.";
    } catch (Exception e) {
      return "Error al guardar el curso: " + e.getMessage();
    }
  }

  @Override
  public String editCourse(Long idCourse, CourseDto courseDto) {

    Course course = getCourseById(idCourse);
    if (course != null) {
      course.setName(courseDto.getName());
      course.setEndDate(courseDto.getEndDate());
      course.setModality(courseDto.getModality());
      courseRepo.save(course);
      return "Curso de ID '" + course.getIdCourse() + "' fue editado correctamente.";
    } else {
      return "Curso con ID '" + idCourse + "' no se ha encontrado.";
    }

  }

  @Override
  public String deleteById(Long idCourse) {

    if(getCourseById(idCourse) != null){
      try{
      courseRepo.deleteById(idCourse);
      return "Curso de ID '" + idCourse + "' fue eliminado correctamente.";
      } catch (RuntimeException e) {
        return "Se produjo un error." +e.getMessage();
      }
    } else{
      return "El curso con ID '"+idCourse+"' no existe.";
    }
  }
}
