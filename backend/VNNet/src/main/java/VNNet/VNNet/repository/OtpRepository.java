package VNNet.VNNet.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import VNNet.VNNet.model.Otp;

public interface OtpRepository extends JpaRepository<Otp, Long> {
    Otp findByUserId(Long userId);
}
