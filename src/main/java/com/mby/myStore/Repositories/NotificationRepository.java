package com.mby.myStore.Repositories;

import com.mby.myStore.Model.Notification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NotificationRepository extends JpaRepository<Notification, Long> {

    // Trae las globales (null) y las del cliente específico ordenadas por las más recientes
    @Query("SELECT n FROM Notification n WHERE n.clientId IS NULL OR n.clientId = :clientId ORDER BY n.createdAt DESC")
    List<Notification> findInboxesByClientId(@Param("clientId") Long clientId);
}