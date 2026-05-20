package ru.miratorg.solid.isp.pravilno;

public class PackingDepartmentWorker implements Packer {

    private String name;

    public PackingDepartmentWorker(String name) {
        this.name = name;
    }

    @Override
    public void packProduct() {
        System.out.println(" Упаковщик " + name
                + " упаковывает продукт в вакуумную упаковку. ✓");
    }
}