package com.ashok.teacherapp.service;

import com.ashok.teacherapp.model.Teacher;
import com.ashok.teacherapp.repository.TeacherRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TeacherService {

    private final TeacherRepository repo;

    public TeacherService(TeacherRepository repo) {
        this.repo = repo;
    }

    public Teacher addTeacher(Teacher teacher) {
        return repo.save(teacher);
    }

    public List<Teacher> getAll() {
        return repo.findAll();
    }

    public Teacher update(Long id, Teacher t) {
        Teacher old = repo.findById(id).orElseThrow();
        old.setName(t.getName());
        old.setSubject(t.getSubject());
        return repo.save(old);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
