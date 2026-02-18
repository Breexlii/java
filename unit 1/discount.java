import java.util.Scanner;

public class discount {
    public static void main (String[] args){
        String message= "The price of the plates are 50% off now";
        System.out.println(message);

        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the discount percentage: ");
        String discount = scan.nextLine(); 
        String newMessage = message.substring(0, message.indexOf("50")) + discount  + message.substring(message.indexOf("50") + 2);
        System.out.println(newMessage);

   }
}

// variables are artibutes
// methods are actions