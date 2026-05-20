package ru.miratorg.solid.isp.nepravilno;

public class PackerWorker implements MiratorgWorker {

    private String name;

    public PackerWorker(String name) {
        this.name = name;
    }

    @Override
    public void packProduct() {
        System.out.println(" Упаковщик " + name + " упаковывает продукт в вакуумную упаковку.");
    }

    @Override
    public void cutMeat() {
        throw new UnsupportedOperationException(
            "Упаковщик " + name + " не умеет разделывать мясо!");
    }

    @Override
    public void runChemicalAnalysis() {
        throw new UnsupportedOperationException(
            "Упаковщик " + name + " не проводит химический анализ!");
    }

    @Override
    public void auditTraceability() {
        throw new UnsupportedOperationException(
            "Упаковщик " + name + " не занимается аудитом прослеживаемости!");
    }
}