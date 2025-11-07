package interfaces.messenger;

public class WhatsApp implements IMessenger{
    @Override
    public void sendMessage() {
        System.out.println("отправляем сообщеие в WhatsApp");
    }

    @Override
    public void getMessage() {
        System.out.println("получаем сообщение от WhatsApp");
    }
}
