public class StringPractice {
    public static void main (String[] args){
        String name = "Password";

//        int length = name.length();
//        char letter = name.charAt(0);
//        int index = name.indexOf("a");
//        int lastIndex = name.lastIndexOf("a");

        //name = name.toUpperCase(); //string to uppercase
        //name = name.toLowerCase(); //string to uppercase
        //name = name.trim(); //trims spaces before and after of name "    Salekin     "
        //name = name.replace("a", "i"); //replaces a with i

//        System.out.println(length);
//        System.out.println(letter);
//        System.out.println(index);
//        System.out.println(lastIndex);
//        System.out.println(name);
          //System.out.println(name.isEmpty());

        /*
        if (name.isEmpty()){
            System.out.println("Your name is empty!");
        }
        else {
            System.out.println("Hello, " + name);
        }
         */

//        if (name.contains(" ")){
//            System.out.println("Your name contains a space.");
//        }
//        else {
//            System.out.println("Your name does not contain a space.");
//        }

//        if (name.equals("password")){ //checks if the string is equal to name. case sensitive
//            System.out.println("Your name cannot be password.");
//        }
//        else {
//            System.out.println("Hello, " + name);
//        }
        if (name.equalsIgnoreCase("password")){ //checks if the string is equal to name, ignoring case
            System.out.println("Your name cannot be password.");
        }
        else {
            System.out.println("Hello, " + name);
        }



    }

}
