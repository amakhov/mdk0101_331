import java.util.Scanner;

public class SalaryUpdater {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите текущее количество зарплаты:");
        int salary = scanner.nextInt();
        System.out.print("ВВедите число на которое хотите увеличить зарплату:");
        int increase = scanner.nextInt();
        salary += increase;
        System.out.println("Новая зарплата:" + salary);
        scanner.close();
    }
}
