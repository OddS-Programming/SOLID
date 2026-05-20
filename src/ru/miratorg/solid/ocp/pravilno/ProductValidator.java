package ru.miratorg.solid.ocp.pravilno;

public interface ProductValidator {
    boolean isValid(double weight, double fatPercent);
    String getProductType();
}