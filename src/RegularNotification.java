public class RegularNotification implements Notification {
    private final MessageSender sender;

    public RegularNotification(MessageSender sender) {
        this.sender = sender;
    }

    @Override
    public void send(String message) {
        sender.sendMessage(message);
    }
}
