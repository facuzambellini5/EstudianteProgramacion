package com.EstudianteProgramacion.EstudianteProgramacion.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.EstudianteProgramacion.EstudianteProgramacion.models.Course;

@Repository
public interface ICourseRepository extends JpaRepository<Course, Long> {}
