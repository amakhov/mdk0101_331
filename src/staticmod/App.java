package staticmod;

public class App {
    public static void main(String[] args) {
        Util.max = 100;
        Util.min = 49;

        Math.max(4,6);

        System.out.println(Util.max);
        System.out.println(Util.PI);
        System.out.println(Util.random(5,10));
    }
}
