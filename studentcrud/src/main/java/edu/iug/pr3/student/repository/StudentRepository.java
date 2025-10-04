package edu.iug.pr3.student.repository;

import edu.iug.pr3.student.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {
}
