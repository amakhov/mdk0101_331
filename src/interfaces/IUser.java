package interfaces;

public interface IUser {
    default void enterInfo() {
        System.out.println("Авторизированный пользователь");
    }

    String getUserName();
    String getToken(byte[] s);
}
