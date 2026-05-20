package ru.miratorg.solid.ocp.pravilno;

public class KebabValidator implements ProductValidator {

    @Override
    public boolean isValid(double weight, double fatPercent) {
        return weight >= 500 && weight <= 2000 && fatPercent <= 30.0;
    }

    @Override
    public String getProductType() {
        return "KEBAB";
    }
}