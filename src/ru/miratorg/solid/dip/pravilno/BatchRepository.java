package ru.miratorg.solid.dip.pravilno;


public interface BatchRepository {
    void save(String batchId, String productType, double weight);
}