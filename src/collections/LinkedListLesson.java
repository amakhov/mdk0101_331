package collections;

import java.util.LinkedList;

public class LinkedListLesson {
    public static void main(String[] args) {
        /*
        LinkedList - двунаправленный связный список
        можно хранить null, можно хранить дублирующие элементы,
        порядок хранения элементов соответсвует порядку добавления
        нельзя задать первоначальную емкость и уменьшить емкость по размеру
         */

        String str1 = new String("Hello World");
        String str2 = new String("My names is ...");
        String str3 = new String("Java");
        String str4 = new String("Kolpino forever");

        LinkedList<String> collect = new LinkedList<>();
        collect.add(str1);
        collect.add(str3);
        collect.add(1, str2);  // на 1 индекс добавляем str2

        System.out.println(collect);
        collect.remove(1); // удаление
        System.out.println(collect);
        collect.addFirst(str4);
        System.out.println(collect);
        /*
        В отличие от удаления ArrayList тут нет никаких сдвигов элементов
        массива и тому подобное.
        Мы просто переопределяем ссылки у элементов.

        add(), remove(), indexof(), clear(),
        contains() - содержится элемент в списке
        set() - вставка элемента с заменой
        size()

        Методы которые есть у LinkedList
        addFirst(), addLast() - методы для добавления элемента
        в начало/ конец списка.
         */
    }
}
