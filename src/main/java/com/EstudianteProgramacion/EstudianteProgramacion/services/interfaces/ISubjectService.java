package com.EstudianteProgramacion.EstudianteProgramacion.services.interfaces;

import com.EstudianteProgramacion.EstudianteProgramacion.dtos.SubjectDto;
import com.EstudianteProgramacion.EstudianteProgramacion.models.Subject;

import java.util.List;

public interface ISubjectService {

    List<Subject> getSubjects();

    Subject getSubjectById(Long idSubject);

    String saveSubject(SubjectDto subjectDto);

    String editSubject(Long idSubject, SubjectDto subjectDto);

    String deleteById(Long idSubject);

}
