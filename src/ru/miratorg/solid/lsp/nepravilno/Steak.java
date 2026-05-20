package ru.miratorg.solid.lsp.nepravilno;

public class Steak extends MeatProduct {

    public Steak(double weight) {
        super("Стейк Рибай Мираторг", weight);
    }

    @Override
    public void slice() {
        System.out.println(" Стейк " + name + " нарезается на порции по 200г.");
    }
}