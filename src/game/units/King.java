package game.units;

import game.base.AppSettings;
import game.base.BattleUnit;
import game.base.Unit;

// Класс King наследует от класса Unit
// Класс King расширяет класс Unit
// Класс King - дочерний класс
// Класс Unit - родительский класс (суперкласс)

public class King extends Unit {
    private int gold = AppSettings.GOLD;
    private BattleUnit[] army;

    // конструкторы не наследуются
    public King(int healthScore) {
        super(healthScore); // вызов конструктора родителя
    }

    // создание армии
    public void generateArmy() {
        if (gold < AppSettings.ARMY_PRICE) {
            System.out.println("Не хватает. " +
                    "Стоимость армии " + AppSettings.ARMY_PRICE);
            return; // прерываем работу метода
        }
        gold -= AppSettings.ARMY_PRICE;
    }

    public void startBattle() {
        // TODO: написать реализацию метода
    }

    // переопределение метода родителя или интерфейса
    @Override // необязательная аннотация времени компиляци
    public void rest() {
        super.rest(); // вызываем метод родителя
    }

    // метод rest перегружен
    // одинаковые названия, но разное кол-во аргументов или их типов
    // final метода нельзя переопределить в дочерних классах
    public final void rest(Unit unit) {
        if (gold < 20) return;
        gold =- 20;
        plusHealth(10);
        unit.plusHealth(5);
    }

}
