public class objectsandclass {
    public static void main (String[] args){
        String message = new String("Welcome to mr bits and mrs bytes general store");

        System.out.println(message);

        message = "Today's special is pirates all pirates are 50% off";
        String oldWord = "pirates";
        String newWord = "plates";

        int msglocation = message.indexOf(oldWord);
        message = message.substring(0,msglocation) + newWord + message.substring(msglocation + oldWord.length());
        System.out.println(message);

        msglocation = message.indexOf(oldWord);
        message = message.substring(0,msglocation) + newWord + message.substring(msglocation + oldWord.length());
        System.out.println(message);

        int percentage = (int) (Math.random()*41) + 20;
        message = message.substring(0, message.indexOf("50")) + percentage  + message.substring(message.indexOf("50") + 2);
        System.out.println(message);

    }
}
