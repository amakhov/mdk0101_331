package interfaces.messenger;

public class Max implements IMessenger {
    @Override
    public void sendMessage() {
        System.out.println("отправляем сообщеие в MAX");
    }

    @Override
    public void getMessage() {
        System.out.println("получаем сообщение от MAX");
    }
}
