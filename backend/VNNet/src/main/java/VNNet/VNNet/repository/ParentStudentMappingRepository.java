package VNNet.VNNet.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import VNNet.VNNet.model.ParentStudentMapping;
import VNNet.VNNet.model.ParentStudentMappingId;

import java.util.List;

public interface ParentStudentMappingRepository extends JpaRepository<ParentStudentMapping, ParentStudentMappingId> {
    List<ParentStudentMapping> findByUserId(Long userId);
    boolean existsByUserIdAndStudentId(Long userId, Long studentId);
}
