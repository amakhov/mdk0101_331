package staticmod;

public class Util {
    public static int max;
    public static int min;
    public final static double PI;

    // приватный конструктор
    private Util() {}

    // статический блок инициализации статических свойств(переменных_
    // вызов статических методов
    // инструкции выполняются один раз при загрузке класса
    static {
        PI = 3.14;
    }

    // статик методы нельзя переопределить в дочерних классах
    public static int random(int min, int max) {
        return (int) (min + Math.random() * max + Math.random());
    }
}
