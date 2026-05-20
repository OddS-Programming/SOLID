package ru.miratorg.solid.srp.pravilno;

public class BatchRepository {

    public void save(MeatBatch batch) {
        System.out.println("[Репозиторий] Подключение к БД...");
        System.out.println("[Репозиторий] INSERT INTO batches VALUES ('"
                + batch.getBatchId() + "', '"
                + batch.getProductType() + "', "
                + batch.getWeight() + ", '"
                + batch.getProductionDate() + "')");
        System.out.println("[Репозиторий] Партия " + batch.getBatchId() + " успешно сохранена.");
    }
}