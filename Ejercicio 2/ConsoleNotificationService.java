public class ConsoleNotificationService implements NotificationService {
    @Override
    public void notify(String message) {
        System.out.println("[CONSOLE] " + message);
    }
    
    @Override
    public String getType() {
        return "CONSOLE";
    }
}