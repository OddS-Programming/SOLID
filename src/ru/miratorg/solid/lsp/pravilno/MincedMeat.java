package ru.miratorg.solid.lsp.pravilno;

public class MincedMeat extends MeatProduct {

    public MincedMeat(double weight) {
        super("Фарш говяжий Мираторг", weight);
    }

    @Override
    public String getDescription() {
        return name + " | Вес: " + weight + "г | Категория: охлаждённый фарш";
    }

    public void grind() {
        System.out.println(name + " прошёл через волчок. Готов к упаковке. ✓");
    }
}