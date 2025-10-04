public class UrgentNotification implements Notification {
    private final MessageSender sender;

    public UrgentNotification(MessageSender sender) {
        this.sender = sender;
    }

    @Override
    public void send(String message) {
        System.out.println("[URGENT]");
        sender.sendMessage(message);
    }
}
