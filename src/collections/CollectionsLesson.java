package collections;

import java.util.ArrayList;
import java.util.LinkedList;

public class CollectionsLesson {
    public static void main(String[] args) {
        Student student1 = new Student(1, "Maxim", 18);
        Student student2 = new Student(2,"Anna", 21);
        Student student3 = new Student(3,"Pavel", 23);
        Student student4 = new Student(4,"Vasya", 20);
        Student student5 = new Student(5, "Helene", 22);
        /*
         ArrayList
         - реализован на основе массива
         - можно хранить null
         - можно хранить дублирующие элементы
         - порядок хранения элементов соотвествует порядку добавления
         */

        ArrayList<Student> studentsList = new ArrayList<>();
        // по умолчанию на 10 элементов
        // в скобках указываем нужное количестов
        ArrayList<Student> studentsList2 = new ArrayList<>(30);

        // добавление элементов
        studentsList.add(student1);
        studentsList.add(student2);
        studentsList.add(student3);
        studentsList.add(student4);
        studentsList.add(student5);
        studentsList.add(5, student3);

        // количество элементов коллекиций
        System.out.println(studentsList.size());
        // получение элемента по индексу
        System.out.println(studentsList.get(1));
        // удаление
        Student remove = studentsList.remove(2);
        System.out.println(remove);

        for(Student student: studentsList) {
            System.out.print(student.getId());
            System.out.println(student.getName());
        }

        studentsList2.trimToSize(); // емкость 30





    }
}
