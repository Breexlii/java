public class javacafeedi {
    public static void main(String[] args) {
        // order details
        String order = "medium oat milk latte, extra hot";

        String milkCartoon = "";
        int steamTemperature = 0;
        String mugType = "";
        String plateType = "";

        // temperature
        if (order.indexOf("extra hot") != -1)
        {
         steamTemperature = 170;
        }
        else
        {
         steamTemperature = 150;
        }

        if (order.indexOf("extra hot") != -1 && order.indexOf("oat") != -1)
        {
         steamTemperature = 165;
        }

        // mug size
         if (order.indexOf("medium") != -1)
         {
            mugType = "regular mug";
            plateType = "small plate";
         }
         else if (order.indexOf("small") != -1)
         {
            mugType = "small mug";
            plateType = "saucer";
         }
         else
         {
            mugType = "tall mug";
            plateType = "large plate";
         }

         // milk type
         if (order.indexOf("almond") != -1)
         {
            milkCartoon = "almond milk cartoon";
         }
         else if (order.indexOf("oat") != -1)
         {
            milkCartoon = "oat milk cartoon";
         }
         else
         {
            milkCartoon = "regular milk cartoon";
         }

         System.out.println("Jada starts making the drink order: ");
         System.out.println("Pour the milk from the " + milkCartoon);
         System.out.println("Steam milk to " + steamTemperature + " degrees");
         System.out.println("𓏵 Serve in a " + mugType + " on " + plateType);
         System.out.println("Order ready.ᐟ.ᐟ " + order + " steamed to " + steamTemperature);
    }
}
