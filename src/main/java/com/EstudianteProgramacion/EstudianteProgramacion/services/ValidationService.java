package com.EstudianteProgramacion.EstudianteProgramacion.services;

import com.EstudianteProgramacion.EstudianteProgramacion.models.Course;
import com.EstudianteProgramacion.EstudianteProgramacion.models.Subject;
import com.EstudianteProgramacion.EstudianteProgramacion.repositories.ICourseRepository;
import com.EstudianteProgramacion.EstudianteProgramacion.repositories.ISubjectRepository;
import com.EstudianteProgramacion.EstudianteProgramacion.services.interfaces.IValidationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ValidationService implements IValidationService {

    @Autowired
    private ICourseRepository courseRepo;

    @Autowired
    private ISubjectRepository subjectRepo;


    @Override
    public Course validateCourse(Long idCourse) {
        Course course = courseRepo.findById(idCourse).orElse(null);
        if (course != null){
            return course;
        }else{
            throw new RuntimeException("El curso no existe.");
        }
    }

    @Override
    public Subject validateSubject(Long idSubject) {
        Subject subject = subjectRepo.findById(idSubject).orElse(null);
        if (subject != null){
            return subject;
        }else{
            throw new RuntimeException("El tema no existe.");
        }
    }
}
