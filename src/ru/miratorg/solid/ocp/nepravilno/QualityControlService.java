package ru.miratorg.solid.ocp.nepravilno;

public class QualityControlService {

    public boolean validate(String productType, double weight, double fatPercent) {
        switch (productType) {
            case "STEAK":
                boolean steakOk = weight >= 200 && weight <= 500 && fatPercent <= 20.0;
                System.out.println("Стейк: " + (steakOk ? "ГОДЕН" : "БРАК"));
                return steakOk;

            case "SAUSAGE":
                boolean sausageOk = weight >= 300 && weight <= 1000 && fatPercent <= 35.0;
                System.out.println("Колбаса: " + (sausageOk ? "ГОДНА" : "БРАК"));
                return sausageOk;

            case "NUGGETS":
                boolean nuggetsOk = weight >= 100 && weight <= 300 && fatPercent <= 25.0;
                System.out.println("Наггетсы: " + (nuggetsOk ? "ГОДНЫ" : "БРАК"));
                return nuggetsOk;

            default:
                System.out.println("Неизвестный тип продукта: " + productType);
                return false;
        }
    }
}