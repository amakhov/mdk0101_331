package interfaces.messenger;

public class Client {
    private IMessenger messenger;

    public void setMessenger(IMessenger messenger) {
        this.messenger = messenger;
    }

    public void sendMessage() {
        if (messenger != null) {
            messenger.sendMessage();
        } else {
            System.out.println("Мессенджер не установлен!");
        }
    }

}
