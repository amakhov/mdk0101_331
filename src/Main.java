public class Main {
    public static void main(String[] args) {
    Worker diana = new Worker("Diana","Ignateva",117,999999);
    Worker evgen = new Worker("Engen","Kazakov",30,10090);
        Worker ilya = new Worker("Ilya","Mayrov",28,30000);
        Worker ivan = new Worker("Ivan","Crilov",24,40000);
        Worker arina = new Worker("Arina","Parfenov", 900,45000900);
        Worker danil = new Worker("Danil","Tsvetkov",87,47896746);
        Worker egor = new Worker("Egor","Borisov",454,202022);
        Worker anna = new Worker("Anna","Kostyleva",27,100000);
        Worker aleksandr = new Worker("Aleksandr","Zorichev",33,45871);
        Worker artur = new Worker("Artur","Pavlov",26,100_000);
        Company abc = new Company(400);
        abc.AddWorker(anna);
        abc.AddWorker(artur);
        System.out.println("Зарплата у " + artur.getName());
        System.out.println(artur.getSalary());

        abc.addPrice(artur, 50000);

        System.out.println("Новая зарплата у " + artur.getName());
        System.out.println(artur.getSalary());

        abc.print();

    }
}
