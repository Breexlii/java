public class toyrobot {

    // instance variables (attributes)
    private String name;
    private String color;
    private int xposition;
    private int yposition;
    private String direction;  
    public  String result;
    public static void main(String[] args) {
        
        }
    // constructor without parameters
    public toyrobot() {
            name = "Wally";
            color = "Blue";
            xposition = 0;
            yposition = 0;
            direction = "North";
            result = name + " " + color;
        }
        // constructor with parameters
        public toyrobot(String toyName, String toyColor) {
            name = toyName;
            color = toyColor;
        

    }
}


// methods are actions or behaviors 
// attributes are variables that hold data
// static means the method or variable belongs to the class, not to any specific instance of the class
// constructor is a special method that is called when an object is created (there is a no parameter constructor and a parameterized constructor)