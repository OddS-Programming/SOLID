package ru.miratorg.solid.isp.pravilno;

public class SeniorButcherWorker implements Butcher, QualityAnalyst {

    private String name;

    public SeniorButcherWorker(String name) {
        this.name = name;
    }

    @Override
    public void cutMeat() {
        System.out.println(" Старший обвальщик " + name
                + " разделывает говяжью полутушу. ✓");
    }

    @Override
    public void runChemicalAnalysis() {
        System.out.println("[ISP Compliance] Старший обвальщик " + name
                + " проводит экспресс-анализ pH мяса: 5.8 — норма. ✓");
    }
}