public class BridgePatternDemo {
    public static void main(String[] args) {
        Notification urgentEmail = new UrgentNotification(new EmailSender());
        Notification regularSms = new RegularNotification(new SmsSender());
        Notification urgentPush = new UrgentNotification(new PushSender());

        urgentEmail.send("Server is down!");
        regularSms.send("Your OTP is 1234");
        urgentPush.send("Update available!");
    }
}
