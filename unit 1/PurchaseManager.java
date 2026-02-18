public class PurchaseManager {
    public static void main(String[] args) {
        System.out.println((Math.random()*10)+1);
      //  double tax= getTax(100.0);
       // System.out.println(tax);
}
    public static double getTax(double amount) {
        double taxRate = 0.08; // 8% tax rate
        return amount * taxRate;
    }
}
