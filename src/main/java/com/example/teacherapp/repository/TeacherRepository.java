package com.example.teacherapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.teacherapp.model.Teacher;

public interface TeacherRepository extends JpaRepository<Teacher, Integer> {
}
