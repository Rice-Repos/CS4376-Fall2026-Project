import java.util.*;

class ValidateUserClass {
    public static boolean checkValid(String s){
        return s.equalsIgnoreCase("123");   //returns true if password matches
    }
}

public class Main {
    public static void main(String[] args) {

        boolean userFlag = false;   //user validated flag
        Scanner myScan = new Scanner(System.in); //instantiate scanner

        System.out.println("Hello and welcome!");
        do {
            System.out.println("please enter your name...");
            String inputName = myScan.nextLine(); //stores the username input
            System.out.println("please enter your password...");
            String inputPass = myScan.nextLine(); //stores the password input

            if(ValidateUserClass.checkValid(inputPass)){    //user validation loop
                userFlag = true;
                System.out.printf("Thank you, %s!", inputName);
            }
            else{
                System.out.println("That is not correct. Please try again.");
            }
        } while(!userFlag);


    }
}