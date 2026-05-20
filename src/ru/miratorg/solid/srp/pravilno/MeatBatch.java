package ru.miratorg.solid.srp.pravilno;

import java.time.LocalDate;

public class MeatBatch {
    private final String batchId;
    private final String productType;
    private final double weight;
    private final LocalDate productionDate;
    private final double temperatureCelsius;

    public MeatBatch(String batchId, String productType, double weight, LocalDate productionDate, double temperatureCelsius) {
        this.batchId = batchId;
        this.productType = productType;
        this.weight = weight;
        this.productionDate = productionDate;
        this.temperatureCelsius = temperatureCelsius;
    }

    public String getBatchId() { return batchId; }
    public String getProductType() { return productType; }
    public double getWeight() { return weight; }
    public LocalDate getProductionDate() { return productionDate; }
    public double getTemperatureCelsius() { return temperatureCelsius; }
}