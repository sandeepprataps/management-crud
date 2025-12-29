package com.example.teacherapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.teacherapp.model.Teacher;
import com.example.teacherapp.service.TeacherService;

@RestController
@RequestMapping("/teachers")
@CrossOrigin
public class TeacherController {

    @Autowired
    private TeacherService service;

    // CREATE
    @PostMapping
    public Teacher addTeacher(@RequestBody Teacher teacher) {
        return service.saveTeacher(teacher);
    }

    // READ
    @GetMapping
    public List<Teacher> getAllTeachers() {
        return service.getAllTeachers();
    }

    // UPDATE
    @PutMapping("/{id}")
    public Teacher updateTeacher(@PathVariable int id,
                                 @RequestBody Teacher teacher) {
        return service.updateTeacher(id, teacher);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public void deleteTeacher(@PathVariable int id) {
        service.deleteTeacher(id);
    }
}
