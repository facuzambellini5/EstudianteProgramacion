package com.EstudianteProgramacion.EstudianteProgramacion.controllers;


import com.EstudianteProgramacion.EstudianteProgramacion.dtos.CourseDto;
import com.EstudianteProgramacion.EstudianteProgramacion.services.interfaces.ICourseService;
import com.EstudianteProgramacion.EstudianteProgramacion.models.Course;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("course")
public class CourseController {

    @Autowired
    private ICourseService courseServ;

    @GetMapping("/get")
    public List<Course> getCourses(){
        return courseServ.getCourses();
    }

    @GetMapping("/get/{idCourse}")
    public Course getCourseById(@PathVariable Long idCourse){
        return courseServ.getCourseById(idCourse);
    }

    @PostMapping("/save")
    public String saveCourse(@RequestBody CourseDto courseDto){
        return courseServ.saveCourse(courseDto);
    }

    @PutMapping("/edit/{idCourse}")
    public String editCourse(@PathVariable Long idCourse,
                             @RequestBody CourseDto courseDto){
        return courseServ.editCourse(idCourse, courseDto);
    }

    @DeleteMapping("/delete/{idCourse}")
    public String deleteById(@PathVariable Long idCourse){
        return courseServ.deleteById(idCourse);
    }

}
