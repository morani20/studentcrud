package edu.iug.pr3.student.service;

import edu.iug.pr3.student.model.Student;
import edu.iug.pr3.student.repository.StudentRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class StudentService {

    private final StudentRepository repo;

    public StudentService(StudentRepository repo) {
        this.repo = repo;
    }

    public List<Student> findAll() { return repo.findAll(); }

    public Student findById(Long id) {
        return repo.findById(id).orElseThrow(() -> new IllegalArgumentException("Student not found: " + id));
    }

    public Student create(Student s) { s.setId(null); return repo.save(s); }

    public Student update(Long id, Student s) {
        Student exist = findById(id);
        exist.setName(s.getName());
        exist.setMajor(s.getMajor());
        exist.setGrade(s.getGrade());
        return repo.save(exist);
    }

    public void delete(Long id) { repo.deleteById(id); }
}
