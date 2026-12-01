package at.htlhl.sew2.oop;

public class Car {
    private String model; // "VW ID.3", "VW Tiguan", "Renault Twingo"
    private int power; //horsepower 150, 90, 290

    public Car() {
        IO.println("Instanz erzeugt!");
    }

    public Car(String pModel, int pPower) {
        this.model = pModel;
        this.power = pPower;
    }

    void boostPower(int additionalPower){
        this.power = this.power + additionalPower;
    }

    //setter-Methode für power
    void setPower(int pPower){
        if (pPower <= 0){
            IO.println("Sicher nicht! Leistung " + pPower + " nicht zulässig");
            return;
        }
        this.power = pPower;
    }

    //setter-Methode für model
    void setModel(String pModel){
        this.model = pModel;
    }

    //getter-Methode für power
    int getPower(){
        return this.power;
    }

    String getModel(){
        return this.model;
    }

    @Override
    public String toString(){
        return (
                "\n" + getClass().getSimpleName() +
                        "\nmodel: " + this.model +
                        "\npower: " + this.power +
                        "\n"
        );
    }
}
