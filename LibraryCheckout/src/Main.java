import java.util.*;

class ValidateUserClass {
    public static boolean checkValid(String s){
        return s.equalsIgnoreCase("123");
    }
}
public class Main {
    public static void main(String[] args) {

        boolean userFlag = false;   //user validated flag
        Scanner myScan = new Scanner(System.in); //instantiate scanner

        System.out.println("Hello and welcome!");
        do {
            System.out.println("please enter your name...");
            String inputName = myScan.nextLine();
            System.out.println("please enter your password...");
            String inputPass = myScan.nextLine();

            if(ValidateUserClass.checkValid(inputPass)){
                userFlag = true;
                System.out.printf("Thank you, %s!", inputName);
            }
            else{
                System.out.println("That is not correct. Please try again.");
            }
        } while(!userFlag);


    }
}