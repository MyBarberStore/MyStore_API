package com.mby.myStore.Model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;


@Getter
@Setter
@Entity
@Table(name = "notifications")
public class Notification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false, length = 500)
    private String message;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private NotificationType type;

    @Column(nullable = false)
    private LocalDateTime createdAt;

    // Si es null, la notificación es global (para todos). Si tiene ID, es dirigida.
    @Column(name = "client_id", nullable = true)
    private Long clientId;

    // Constructor por defecto requerido por Hibernate
    public Notification() {
    }

    public Notification(String title, String message, NotificationType type, Long clientId) {
        this.title = title;
        this.message = message;
        this.type = type;
        this.clientId = clientId;
        this.createdAt = LocalDateTime.now();
    }
}
