package interfaces;

public interface IAuthorization {
    // интерфейсы не могут содержать обычные методы с реализацией, свойств, конструкторов

    // интерфес может содержать абстрактные методы
    String getToken(byte[] s);
    String getLogin();
    String getPassword();

    // default методы - методы с реализацией
    default void enterInfo(String message) {
        System.out.println("Авторизация прошла " + message + getLogin());
    }

    // static методы с реализацией
    static void staticVod() {
        System.out.println("Статитеческий метод");
    }
}
