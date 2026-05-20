package ru.miratorg.solid.ocp.pravilno;

import java.util.ArrayList;
import java.util.List;

public class QualityControlService {

    private final List<ProductValidator> validators = new ArrayList<>();

    public void addValidator(ProductValidator validator) {
        validators.add(validator);
    }

    public boolean validate(String productType, double weight, double fatPercent) {
        for (ProductValidator validator : validators) {
            if (validator.getProductType().equals(productType)) {
                boolean result = validator.isValid(weight, fatPercent);
                System.out.println(" " + productType + ": " + (result ? "ГОДЕН" : "БРАК")
                        + " (вес=" + weight + "г, жир=" + fatPercent + "%)");
                return result;
            }
        }
        System.out.println("Валидатор для продукта '" + productType + "' не найден.");
        return false;
    }
}