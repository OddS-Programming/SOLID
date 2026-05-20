package ru.miratorg.solid.ocp.pravilno;

public class SausageValidator implements ProductValidator {

    @Override
    public boolean isValid(double weight, double fatPercent) {
        return weight >= 300 && weight <= 1000 && fatPercent <= 35.0;
    }

    @Override
    public String getProductType() {
        return "SAUSAGE";
    }
}