package collections;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Set;

public class HashMapLesson {
    public static void main(String[] args) {
        /*
        Ассоциативный массив
        Словарь, карта, (сленга "мапа")
        ключ - значение
        в качестве ключей и в качестве значений
        могут выступать любые объекты (числа, строки
        или объекты других классов
         */
        HashMap<Long, String> passport = new HashMap<>();
        passport.put(25252523L, "Вася Писяев");
        passport.put(482828888L, "Игорь Бабич");
        passport.put(482828458L, "Ваня Шестаков");
        passport.put(488866644L, "Даня Меньшиков");
        passport.put(5252387768L, "Азамат Турсунов");

        System.out.println(passport);
        passport.remove(25252523L);
        System.out.println(passport);

        System.out.println(passport.containsKey(4888666644L));
        System.out.println(passport.containsValue("Игорь Бобич"));

     //   String vasyaNumber = passport.get(25252523);

        // получение списка ключей и значений
        Set<Long> numbers = passport.keySet();
        System.out.println("Ключ: " + numbers);

        ArrayList<String> fio = new ArrayList<>(passport.values());
        System.out.println("Значения: "+ fio);


    }
}
