package org.example.notification;

// just prints what it "sent"
public class NotificationServiceImpl implements NotificationService {

    @Override
    public void sendEmail(String to, String message) {
        System.out.println("  [EMAIL sent] to=" + to + " msg=" + message);
    }

    @Override
    public void sendSms(String to, String message) {
        System.out.println("  [SMS sent] to=" + to + " msg=" + message);
    }
}
