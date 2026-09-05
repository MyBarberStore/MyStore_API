package com.mby.myStore.Controllers;

import com.mby.myStore.Model.Notification;
import com.mby.myStore.Services.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/notifications")
public class NotificationController {

    @Autowired
    private NotificationService notificationService;

    /**
     * POST /api/notifications/global
     * Usado por el panel de Angular para mandar ofertas/avisos a todos.
     */
    @PostMapping("/global")
    public ResponseEntity<Notification> createGlobalNotification(@RequestBody Notification request) {
        Notification saved = notificationService.sendGlobalNotification(
                request.getTitle(),
                request.getMessage()
        );
        return ResponseEntity.ok(saved);
    }

    /**
     * POST /api/notifications/direct
     * Usado automáticamente por el servidor cuando se cancela una cita, o manualmente.
     */
    @PostMapping("/direct")
    public ResponseEntity<Notification> createDirectNotification(@RequestBody Notification request) {
        if (request.getClientId() == null) {
            return ResponseEntity.badRequest().build(); // Obligatorio indicar el cliente objetivo
        }
        Notification saved = notificationService.sendDirectNotification(
                request.getClientId(),
                request.getTitle(),
                request.getMessage(),
                request.getType()
        );
        return ResponseEntity.ok(saved);
    }

    /**
     * GET /api/notifications/client/{clientId}
     * Usado por la App de Kotlin para pintar la sección de notificaciones/alertas del usuario.
     */
    @GetMapping("/client/{clientId}")
    public ResponseEntity<List<Notification>> getClientNotifications(@PathVariable Long clientId) {
        List<Notification> list = notificationService.getNotificationsForClient(clientId);
        return ResponseEntity.ok(list);
    }
}