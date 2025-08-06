package com.EstudianteProgramacion.EstudianteProgramacion.services.interfaces;

import com.EstudianteProgramacion.EstudianteProgramacion.models.Course;
import com.EstudianteProgramacion.EstudianteProgramacion.models.Subject;

public interface IValidationService {

    Course validateCourse(Long idCourse);

    Subject validateSubject(Long idSubject);

}
