package ru.miratorg.solid.lsp.nepravilno;

public class MincedMeat extends MeatProduct {

    public MincedMeat(double weight) {
        super("Фарш говяжий Мираторг", weight);
    }

    @Override
    public void slice() {
        throw new UnsupportedOperationException(
            "Фарш нельзя нарезать! Метод slice() неприменим к " + name);
    }
}