package interfaces.messenger;

public class App {
    public static void main(String[] args) {
        Client client = new Client();
        client.setMessenger(new Telegram());
        client.sendMessage();

        Client client1 = new Client();
        client1.setMessenger(new WhatsApp());
        client1.sendMessage();
    }
}
