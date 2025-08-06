package com.EstudianteProgramacion.EstudianteProgramacion.repositories;

import com.EstudianteProgramacion.EstudianteProgramacion.models.Subject;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ISubjectRepository extends JpaRepository<Subject, Long> {}
