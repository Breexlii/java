// Unit 2: Focus on Boolean Expressions and 'if' Statements (Topics 2.1-2.6)

public class javacafeedit {
    public static void main(String[] args) {
        // order details
        String size = "small";
        String milktype = "oat";
        boolean extrahot = true;
        System.out.println(size);

        String milkCartoon = "";
        int steamTemperature = 0;
        String mugType = "";
        String plateType = "";

        // temperature
        if (extrahot)
        {
         steamTemperature = 170;
        }
        else
        {
         steamTemperature = 150;
        }

        if (extrahot && milktype.equals("oat"))
        {
         steamTemperature = 165;
        }

        // mug size
         if (size.equals("medium"))
         {
            mugType = "regular mug";
            plateType = "small plate";
         }
         else if (size.equals("small"))
         {
            mugType = "small mug";
            plateType = "saucer";
         }
         else if (size.equals("large"))
         {
            mugType = "tall mug";
            plateType = "large plate";
         }

         // milk type
         if (milktype.equals("almond"))
         {
            milkCartoon = "almond milk cartoon";
         }
         else if (milktype.equals("oat"))
         {
            milkCartoon = "oat milk cartoon";
         }
         else
         {
            milkCartoon = "regular milk cartoon";
         }

         System.out.println("Jada starts making the drink order");
         System.out.println("Pour the milk from the " + milkCartoon);
         System.out.println("Steam milk to " + steamTemperature + " degrees");
         System.out.println("𓏵 Serve in a " + mugType + " on " + plateType);
         System.out.println("Order ready.ᐟ.ᐟ " + size + " latte " 
                           + milktype + " milk, steamed to " + steamTemperature);
    }
}
