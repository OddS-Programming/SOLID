package ru.miratorg.solid.srp.pravilno;

public class TraceabilityReporter {

    public String generateReport(MeatBatch batch) {
        String report = "MIRATORG|BATCH:" + batch.getBatchId()
                + "|PRODUCT:" + batch.getProductType()
                + "|DATE:" + batch.getProductionDate()
                + "|WT:" + batch.getWeight() + "kg";
        System.out.println("[Прослеживаемость] Сформирован отчёт: " + report);
        return report;
    }
}