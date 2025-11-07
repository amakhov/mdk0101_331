public class Company {
    int income;
    Worker[] staff = new Worker[10];

    public Company(int income) {
        this.income = income;
    }

    public void AddWorker(Worker abc) {
        for(int i = 0; i < staff.length; i++) {
            if (staff[i] == null) {
                staff[i] = abc;
                break;
            }
        }
    }

    public void print() {
        for ( int i = 0; i < staff.length; i++) {
            System.out.println(staff[i]);
        }
    }

        public void addPrice(Worker worker, int bonus){
        int newSalary = worker.getSalary() + bonus;
        worker.setSalary(newSalary);
        }

}
