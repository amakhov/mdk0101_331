package interfaces;

// класс Fish реализует (или имплементирует) интерфейс ISwimmable
// класс (если он не абстрактный) обязан реализовать все методы
// класс может переопределить default методы интерфейса
// класс может реализовать более одного интерфейса

public class Fish implements ISwimmable{
    @Override
    public void swim() {
        System.out.println("Рыбка плыви");
    }
}
