package VNNet.VNNet.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import VNNet.VNNet.model.Student;

import java.util.List;

public interface StudentRepository extends JpaRepository<Student, Long> {
    List<Student> findByTeacher_UserId(Long teacherId);
}
