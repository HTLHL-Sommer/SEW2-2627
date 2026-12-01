package at.htlhl.sew2.oop;

import java.time.LocalDate;

public class Wheel {
    private String brand;
    private double tireTread;
    private char type;
    private LocalDate productionDate;

    public Wheel(String brand, double tireTread, char type, LocalDate productionDate) {
        this.brand = brand;
        this.tireTread = tireTread;
        char typeUpperCase = Character.toUpperCase(type);
        if (typeUpperCase == 'S' || typeUpperCase == 'W' || typeUpperCase == 'G') {
            this.type = typeUpperCase;
        } else {
            IO.println("Falscher Typ");
            this.type = '-';
        }
        this.productionDate = productionDate;
    }

    public void setBrand(String tireName) {
        this.brand = tireName;
    }

    public void setTireTread(double tireTread) {
        this.tireTread = tireTread;
    }

    public String getBrand() {
        return this.brand;
    }

    public double getTireTread() {
        return this.tireTread;
    }

    public void setTireTread(float tireTread) {
        this.tireTread = tireTread;
    }

    public char getType() {
        return this.type;
    }

    public void setType(char type) {
        char typeUpperCase = Character.toUpperCase(type);
        if (typeUpperCase == 'S' || typeUpperCase == 'W' || typeUpperCase == 'G') {
            this.type = typeUpperCase;
        } else {
            IO.println("Falscher Typ");
        }

    }

    public String getStringRepresentation() {
        return "Brand: " + this.brand + ", Tire Tread: " + this.tireTread + ", Type: " + this.type + ", Production Date: " + this.productionDate.toString();
    }
}
