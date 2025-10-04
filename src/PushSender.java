public class PushSender implements MessageSender {
    @Override
    public void sendMessage(String message) {
        System.out.println("Sending Push Notification: " + message);
    }
}
