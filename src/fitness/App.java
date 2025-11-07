package fitness;

import fitness.enums.Gender;
import fitness.enums.TypeSubscription;

import java.time.LocalTime;

public class App {
    // абонементы:
    // дневной (10:00 - 17:00) - зал, бассейн,
    // полный (06:00 - 23:59) - все зоны,
    // разовый (10:00 - 17:00) - зал

    // Три зоны: спортивный зал, групповые занятие, бассейн
    // Зал - 50 человек
    // Групповые занятие - 10 человек
    // Бассейн - 20 человек
    public static void main(String[] args) {
        Fitness a = new Fitness();

        Client Anton = new Client("Anton", Gender.FEMALE, 52, new Subscription(TypeSubscription.FULLTIME));

        a.addGym(Anton, LocalTime.of(15,0));
        a.addSwimPool(Anton, LocalTime.of(15,1));
        a.addGroupExcersize(Anton, LocalTime.of(13,00));
    }
}
