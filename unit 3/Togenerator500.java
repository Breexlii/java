public class Togenerator500 {
    public static void main(String[] args) {
        // create an object of the ToyRobot class using the constructor without parameters
        ToyRobot wally = new ToyRobot();
        System.out.println("My name is " + wally.getName());
        System.out.println(wally.getName() + " is at (" 
        + wally.getX() + ", " 
        + wally.getY() + 
        ") and is facing " 
        + wally.getDirection());
        System.out.println();
        wally.turnOn();
        System.out.println(wally);
        System.out.println();
        wally.turnOff();
        System.out.println(wally);
        // create an object of the ToyRobot class using the constructor with parameters
        ToyRobot robot2 = new ToyRobot("Robo", "Red");
        

    }
}