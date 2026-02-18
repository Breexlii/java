import java.util.*;

public class backwardnames {
    public static void main(String[] args) {
        
        System.out.print("Please enter your name: ");
        Scanner scan = new Scanner(System.in);
        String name = scan.nextLine();
        String backward = "";

        for (int i = name.length()-1; i >= 0; i--) {
            backward = backward + name.substring(i,i+1);
        }
        System.out.println("order ready for " + backward);
    }
}
