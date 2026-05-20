package ru.miratorg.solid.lsp.pravilno;

public abstract class MeatProduct {
    protected String name;
    protected double weight;

    public MeatProduct(String name, double weight) {
        this.name = name;
        this.weight = weight;
    }

    public String getName() { return name; }
    public double getWeight() { return weight; }

    public abstract String getDescription();
}