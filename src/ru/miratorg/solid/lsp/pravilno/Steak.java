package ru.miratorg.solid.lsp.pravilno;

public class Steak extends MeatProduct implements Sliceable {

    public Steak(double weight) {
        super("Стейк Рибай Мираторг", weight);
    }

    @Override
    public void slice() {
        System.out.println( name + " нарезается на порции по 200г. ✓");
    }

    @Override
    public String getDescription() {
        return name + " | Вес: " + weight + "г | Категория: охлаждённый стейк";
    }
}