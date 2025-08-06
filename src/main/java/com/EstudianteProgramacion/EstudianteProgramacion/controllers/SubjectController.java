package com.EstudianteProgramacion.EstudianteProgramacion.controllers;

import com.EstudianteProgramacion.EstudianteProgramacion.dtos.SubjectDto;
import com.EstudianteProgramacion.EstudianteProgramacion.models.Subject;
import com.EstudianteProgramacion.EstudianteProgramacion.services.interfaces.ISubjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/subject")
public class SubjectController {

    @Autowired
    private ISubjectService subjectServ;

    @GetMapping("/get")
    public List<Subject> getSubjects(){
        return subjectServ.getSubjects();
    }

    @GetMapping("/get/{idSubject}")
    public Subject getSubjectById(@PathVariable Long idSubject){
        return subjectServ.getSubjectById(idSubject);
    }

    @PostMapping("/save")
    public String saveSubject(@RequestBody SubjectDto subjectDto){
        return subjectServ.saveSubject(subjectDto);
    }

    @PutMapping("/edit/{idSubject}")
    public String editSubject(@PathVariable Long idSubject,
                              @RequestBody SubjectDto subjectDto){
        return subjectServ.editSubject(idSubject, subjectDto);
    }

    @DeleteMapping("/delete/{idSubject}")
    public String deleteByiD(@PathVariable Long idSubject){
        return subjectServ.deleteById(idSubject);
    }
}
