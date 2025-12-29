package com.example.teacherapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.teacherapp.model.Teacher;
import com.example.teacherapp.repository.TeacherRepository;

@Service
public class TeacherService {

    @Autowired
    private TeacherRepository repository;

    // CREATE
    public Teacher saveTeacher(Teacher teacher) {
        return repository.save(teacher);
    }

    // READ
    public List<Teacher> getAllTeachers() {
        return repository.findAll();
    }

    // UPDATE
    public Teacher updateTeacher(int id, Teacher teacher) {
        teacher.setId(id);
        return repository.save(teacher);
    }

    // DELETE
    public void deleteTeacher(int id) {
        repository.deleteById(id);
    }
}
