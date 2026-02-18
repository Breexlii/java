public class ToyRobot {
    // instance variables (attributes)
    private String name;
    private String color;
    private int xPosition; // x-coordinate of the robot's position
    private int yPosition; // y-coordinate of the robot's position
    private String direction; // direction the robot is facing (e.g., "North", "East", "South", "West")
    private boolean PowereOn; // indicates whether the robot is powered on or off
    private static int totalcount = 0; // static variable to keep track of the number of ToyRobot objects created

    // constructor without parameters
    public ToyRobot() {
        name = "Wally";
        color = "Blue";
        xPosition = 0;
        yPosition = 0;
        direction = "North";
        isPoweredOn = false;
        totalcount++; // increment the total count of ToyRobot objects created
    }
    // constructor with parameters
    public ToyRobot(String toyName, String toyColor, int xPos, int yPos, String toyDirection, boolean powerStatus) {
        name = toyName;
        color = toyColor;
        xPosition = xPos;
        yPosition = yPos;
        direction = toyDirection;
        PowereOn = powerStatus;
        totalcount++; // increment the total count of ToyRobot objects created
    }

    public String getName() {
        return name;
    }

    public int getX() {
        return xPosition;
    }

    public int getY() {
        return yPosition;
    }

    public String getDirection() {
        return direction;
    }

    public static int getTotalCount() {
        return totalcount;
    }

    public void turnOn() {
        PowereOn = true;
    }
    public void turnOff() {
        PowereOn = false;
    }
    public String toString() {

        String ret = "I am a " + color + " robot named " + name + ".\n";
        ret+= "I am facing " + direction + " at position (" + xPosition + ", " + yPosition + ") in my world.\n";

        if (PowereOn) {
            return ret += "I am powered on and ready to move.";
        }

        return ret += "I am currently powered off.";
    }

    public void moveForward(int times) {
        for (int i = 1; i <= times; i++) {
            if (direction.equals("North")) {
                yPosition+=1;
            } else if (direction.equals("East")) {
                xPosition+=1;
            } else if (direction.equals("South")) {
                yPosition-=1;
            } else if (direction.equals("West")) {
                xPosition--;
            }
        }
    }

    public void turnLeft() {
        if (direction.equals("North")) {
            direction = "West";
        } else if (direction.equals("West")) {
            direction = "South";
        } else if (direction.equals("South")) {
            direction = "East";
        } else if (direction.equals("East")) {
            direction = "North";
        }
    }

    public void turnRight(){
        for (int i = 0; i < 3; i++) {
            turnLeft();
        }
    }
    private double distanceTo(ToyRobot other) {
        int dx = Math.abs(this.xPosition - other.xPosition);
        int dy = Math.abs(this.yPosition - other.yPosition);
        return Math.sqrt(Math.pow(dx, 2) + Math.pow(dy, 2));
    }
}
