package at.htlhl.sew2.oop.Robots;

public class Robot {
    public static final String SEPARATOR = ";";
    public static int instanceCount = 0;

    private String color;
    private int energy;
    private boolean canWalk;

    public Robot(String color, int energy, boolean canWalk) {
        this.color = color;
        this.energy = energy;
        this.canWalk = canWalk;
        instanceCount++;
    }

    public Robot() {
        this("grey", 100, false);
    }

    public Robot(String color, int energy) {
        this(color, energy, true);
    }

    public static Robot valueOf(String data, String separator) {
        String[] parts = data.split(separator);
        return new Robot(parts[0], Integer.parseInt(parts[1]), Boolean.parseBoolean(parts[2]));
    }

    public static Robot valueOf(String data) {
        return valueOf(data, SEPARATOR);
    }

    public String getColor() {
        return this.color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public int getEnergy() {
        return this.energy;
    }

    public void setEnergy(int energy) {
        this.energy = Math.clamp(energy, 0, 100);
    }

    public boolean isCanWalk() {
        return this.canWalk;
    }

    public void setCanWalk(boolean canWalk) {
        this.canWalk = canWalk;
    }

    public void charge() {
        setEnergy(100);
    }

    public void charge(int amount) {
        setEnergy(this.energy + amount);
    }

    public void charge(String batteryType) {
        switch (batteryType) {
            case ("small"):
                charge(20);
                break;
            case ("medium"):
                charge(50);
                break;
            case ("large"):
                charge(100);
                break;
            default:
                IO.println("Invalid batteryType");
        }
    }

    public void move(int steps) {
        if (steps * 10 <= this.energy && this.canWalk) {
            this.energy = -steps * 10;
            IO.println("Roboter" + this.color + " geht " + steps + " Schritt(e). Restenergie: " + this.energy);
        } else IO.println("Roboter " + this.color + ": Bewegung nicht möglich!");
    }

    public void move() {
        move(1);
    }

    @Override
    public String toString() {
        return "";
    }
}
