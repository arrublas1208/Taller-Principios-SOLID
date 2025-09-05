public class EmailNotificationService implements NotificationService {
    private String emailAddress;
    
    public EmailNotificationService(String emailAddress) {
        this.emailAddress = emailAddress;
    }
    
    @Override
    public void notify(String message) {
        // Simulación de envío de email
        System.out.println("[EMAIL to " + emailAddress + "] " + message);
    }
    
    @Override
    public String getType() {
        return "EMAIL";
    }
    
    public String getEmailAddress() {
        return emailAddress;
    }
}