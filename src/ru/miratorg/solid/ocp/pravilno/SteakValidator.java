package ru.miratorg.solid.ocp.pravilno;

public class SteakValidator implements ProductValidator {

    @Override
    public boolean isValid(double weight, double fatPercent) {
        return weight >= 200 && weight <= 500 && fatPercent <= 20.0;
    }

    @Override
    public String getProductType() {
        return "STEAK";
    }
}