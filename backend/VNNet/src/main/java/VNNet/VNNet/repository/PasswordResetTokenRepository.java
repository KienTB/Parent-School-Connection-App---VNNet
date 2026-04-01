package VNNet.VNNet.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import VNNet.VNNet.model.PasswordResetToken;

import java.util.Optional;

public interface PasswordResetTokenRepository extends JpaRepository<PasswordResetToken, Long> {
    void deleteByPhoneNumber(String phoneNumber);
    Optional<PasswordResetToken> findByPhoneNumberAndOtpCode(String phoneNumber, String otpCode);
}
