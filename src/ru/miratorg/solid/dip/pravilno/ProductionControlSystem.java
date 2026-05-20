package ru.miratorg.solid.dip.pravilno;


public class ProductionControlSystem {

    private final BatchRepository repository;

    public ProductionControlSystem(BatchRepository repository) {
        this.repository = repository;
    }

    public void produceBatch(String batchId, String productType, double weight) {
        System.out.println("Начинаем производство партии " + batchId + " (" + productType + ")");
        repository.save(batchId, productType, weight);
        System.out.println(" Производство партии " + batchId + " завершено.");
    }
}