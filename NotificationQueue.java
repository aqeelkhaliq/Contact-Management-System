package P1;// NotificationQueue.java (UPDATED with Professional Messages)
import java.util.LinkedList;
import java.util.Queue;

public class NotificationQueue implements INotificationService {
    private final Queue<String> notificationQueue;

    public NotificationQueue() {
        this.notificationQueue = new LinkedList<>();
        // Initialize with professional system notifications
        initializeSystemNotifications();
    }

    private void initializeSystemNotifications() {
        enqueueNotification("System: Contact Management System initialized");
        enqueueNotification("System: Database connection established");
        enqueueNotification("System: 50 sample contacts loaded successfully");
        enqueueNotification("Alert: System ready for operations");
        enqueueNotification("Info: Use search for quick contact lookup");
    }

    @Override
    public void enqueueNotification(String message) {
        String timestamp = java.time.LocalTime.now().format(
            java.time.format.DateTimeFormatter.ofPattern("HH:mm:ss"));
        notificationQueue.offer("[" + timestamp + "] " + message);
        
        // Keep queue size manageable
        if (notificationQueue.size() > 50) {
            notificationQueue.poll();
        }
    }

    @Override
    public String processNextNotification() {
        if (!notificationQueue.isEmpty()) {
            return notificationQueue.poll();
        }
        return "No pending notifications.";
    }

    @Override
    public int getQueueSize() {
        return notificationQueue.size();
    }
    
    // New method to peek at next notification without removing
    public String peekNextNotification() {
        if (!notificationQueue.isEmpty()) {
            return notificationQueue.peek();
        }
        return "Queue is empty";
    }
}