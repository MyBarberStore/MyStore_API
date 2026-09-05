package com.mby.myStore.Services;

import com.mby.myStore.Model.Notification;
import com.mby.myStore.Model.NotificationType;
import com.mby.myStore.Repositories.NotificationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NotificationService {

    @Autowired
    private NotificationRepository notificationRepository;

    /**
     * Envía un aviso masivo a todos los clientes (clientId = null)
     */
    public Notification sendGlobalNotification(String title, String message) {
        Notification notification = new Notification(title, message, NotificationType.AVISO, null);
        return notificationRepository.save(notification);
    }

    /**
     * Envía una notificación dirigida a un único cliente (ej: Cancelación)
     */
    public Notification sendDirectNotification(Long clientId, String title, String message, NotificationType type) {
        Notification notification = new Notification(title, message, type, clientId);
        return notificationRepository.save(notification);
    }

    /**
     * Recupera las notificaciones que debe ver un cliente en su móvil
     */
    public List<Notification> getNotificationsForClient(Long clientId) {
        return notificationRepository.findInboxesByClientId(clientId);
    }
}
