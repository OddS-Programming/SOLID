package ru.miratorg.solid.srp.pravilno;

public class QualityInspector {

    public boolean checkTemperature(MeatBatch batch) {
        double temp = batch.getTemperatureCelsius();
        boolean isOk = temp >= 0.0 && temp <= 4.0;
        if (isOk) {
            System.out.println("[Контроль качества] Партия " + batch.getBatchId()
                    + " прошла температурный контроль: " + temp + "°C — норма.");
        } else {
            System.out.println("[Контроль качества] НАРУШЕНИЕ! Партия " + batch.getBatchId()
                    + " не прошла температурный контроль: " + temp + "°C — вне нормы [0;4]°C!");
        }
        return isOk;
    }
}