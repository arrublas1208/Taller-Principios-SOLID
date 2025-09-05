public class SMSNotificationService implements NotificationService {
    private String phoneNumber;
    
    public SMSNotificationService(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
    
    @Override
    public void notify(String message) {
        // Simulación de envío de SMS
        System.out.println("[SMS to " + phoneNumber + "] " + message);
    }
    
    @Override
    public String getType() {
        return "SMS";
    }
    
    public String getPhoneNumber() {
        return phoneNumber;
    }
}