package VNNet.VNNet.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import VNNet.VNNet.model.Notification;

import java.util.Optional;

public interface NotificationRepository extends JpaRepository<Notification, Long> {
    Optional<Notification> findByTitle(String title);
}
