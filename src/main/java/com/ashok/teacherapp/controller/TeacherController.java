package com.ashok.teacherapp.controller;

import com.ashok.teacherapp.model.Teacher;
import com.ashok.teacherapp.service.TeacherService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/teachers")
public class TeacherController {

    private final TeacherService service;

    public TeacherController(TeacherService service) {
        this.service = service;
    }

    @PostMapping
    public Teacher addTeacher(@RequestBody Teacher teacher) {
        return service.addTeacher(teacher);
    }

    @GetMapping
    public List<Teacher> getAllTeachers() {
        return service.getAll();
    }

    @PutMapping("/{id}")
    public Teacher updateTeacher(@PathVariable Long id, @RequestBody Teacher teacher) {
        return service.update(id, teacher);
    }

    @DeleteMapping("/{id}")
    public void deleteTeacher(@PathVariable Long id) {
        service.delete(id);
    }
}
