package at.htlhl.sew2.oop.Robots;

public class RobotGame {
    static void main() {
        IO.println(Robot.instanceCount);

        // Robot 1
        Robot robot1 = new Robot("green", 75, true);

        // Robot 2
        Robot robot2 = new Robot("blue", -5000);

        // Robot 3
        Robot robot3 = new Robot();

        // Print properties of all robots
        IO.println("Robot 1: " + robot1.getColor() + ", " + robot1.getEnergy() + ", " + robot1.isCanWalk());
        robot1.move(9);
        robot1.charge();
        robot1.move(10);
        IO.println("Robot 2: " + robot2.getColor() + ", " + robot2.getEnergy() + ", " + robot2.isCanWalk());
        robot2.move();
        robot2.charge(15);
        IO.println("Robot 3: " + robot3.getColor() + ", " + robot3.getEnergy() + ", " + robot3.isCanWalk());
        robot2.move(5);
        robot2.charge("large");

        IO.println(Robot.instanceCount);

        IO.println(robot1.toString());
        IO.println(robot2.toString());
        IO.println(robot3.toString());

        String[] parts = "blue;50;true".split(";");

        String color = parts[0];
        int energy = Integer.parseInt(parts[1]);
        boolean canWalk = Boolean.parseBoolean(parts[2]);

        Robot robot4 = Robot.valueOf("blue;50;true");
        IO.println(robot4.toString());

        Robot robot5 = Robot.valueOf("blue,50,true", ",");
        IO.println(robot5.toString());
    }
}
