package ru.miratorg.solid.dip.nepravilno;


public class MiratorgPostgresRepository {

    public void saveBatch(String batchId, String productType, double weight) {
        System.out.println("[PostgreSQL] Подключение к БД postgresql://miratorg-prod:5432/factory");
        System.out.println("[PostgreSQL] INSERT INTO batches VALUES ('"
                + batchId + "', '" + productType + "', " + weight + ")");
        System.out.println("[PostgreSQL] Партия " + batchId + " сохранена.");
    }
}