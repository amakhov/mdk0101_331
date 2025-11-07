package game.base;

// абстрактный класс
// нельзя создать экземпляр класса
abstract public class Unit {
    // доступ к дочерним классам или внутри пакета
    protected int healthScore;
    private int maxHealthScore;

    public Unit(int healthScore) {
        if (healthScore < 1) {
            // выброс исключения
            throw new IllegalArgumentException("Значение должно быть больше 1");

        }
        this.healthScore = healthScore;
        maxHealthScore = healthScore;
    }

    public boolean isAlive() {
        return healthScore > 0;
    }

    public void plusHealth(int newHelthScore) {
        if (!isAlive()) return;
        this.healthScore = this.healthScore + newHelthScore;
    }

    public void minusHealth(int newHelthScore) {
        if (!isAlive()) return;
        this.healthScore -= newHelthScore;
    }

    public void rest() {
        plusHealth(5);
        System.out.println("Восстанавливает силы");
    }


}
