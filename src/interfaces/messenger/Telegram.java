package interfaces.messenger;

public class Telegram implements IMessenger {

    @Override
    public void sendMessage() {
        System.out.println("отправляем сообщеие в Telegram");
    }

    @Override
    public void getMessage() {
        System.out.println("получаем сообщение от Telegram");
    }
}
