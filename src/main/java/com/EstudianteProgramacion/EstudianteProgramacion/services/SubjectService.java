package com.EstudianteProgramacion.EstudianteProgramacion.services;

import com.EstudianteProgramacion.EstudianteProgramacion.models.Course;
import com.EstudianteProgramacion.EstudianteProgramacion.dtos.SubjectDto;
import com.EstudianteProgramacion.EstudianteProgramacion.models.Subject;
import com.EstudianteProgramacion.EstudianteProgramacion.repositories.ICourseRepository;
import com.EstudianteProgramacion.EstudianteProgramacion.repositories.ISubjectRepository;
import com.EstudianteProgramacion.EstudianteProgramacion.services.interfaces.ISubjectService;
import com.EstudianteProgramacion.EstudianteProgramacion.services.interfaces.IValidationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SubjectService implements ISubjectService {

  @Autowired private ISubjectRepository subjectRepo;

  @Autowired private ICourseRepository courseRepo;

  @Autowired private IValidationService validationServ;

  @Override
  public List<Subject> getSubjects() {
    return subjectRepo.findAll();
  }

  @Override
  public Subject getSubjectById(Long idSubject) {
    return subjectRepo.findById(idSubject).orElse(null);
  }

  @Override
  public String saveSubject(SubjectDto subjectDto) {
    Subject subject = new Subject();
    Course course = validationServ.validateCourse(subjectDto.getIdCourse());

    subject.setName(subjectDto.getName());
    subject.setDescription(subjectDto.getDescription());
    subject.setCourse(course);

    course.getSubjects().add(subject);

    try {
      subjectRepo.save(subject);
      courseRepo.save(course);
      return "Se ha guardado correctamente";
    } catch (RuntimeException e) {
      return "Se ha producido un error"+e.getMessage();
    }
  }

  @Override
  public String editSubject(Long idSubject, SubjectDto subjectDto) {

    Subject subject = validationServ.validateSubject(idSubject);

    subject.setName(subjectDto.getName());
    subject.setDescription(subjectDto.getDescription());

    Course previousCourse = subject.getCourse();
    Course newCourse = validationServ.validateCourse(subjectDto.getIdCourse());

    if (!previousCourse.getIdCourse().equals(newCourse.getIdCourse())) {
      subject.setCourse(newCourse);
      newCourse.getSubjects().add(subject);
      previousCourse.getSubjects().remove(subject);

      courseRepo.save(previousCourse);
      courseRepo.save(newCourse);
    }
    subjectRepo.save(subject);

    return "El tema fue editado correctamente.";
  }

  @Override
  public String deleteById(Long idSubject) {

    if(getSubjectById(idSubject) != null){
      try {
        subjectRepo.deleteById(idSubject);
        return "Tema eliminado correctamente.";
      } catch (RuntimeException e) {
        return "Se produjo un error." + e.getMessage();
      }
    }else {
      return "Tema de ID: '"+idSubject+"' no existe.";
    }
  }
}
