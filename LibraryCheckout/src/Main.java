import java.util.*;

class ValidateUserClass {
    public static boolean checkValid(String s){
        return s.equalsIgnoreCase("StudentUser");
    }
}
public class Main {
    public static void main(String[] args) {

        boolean userFlag = false;

        Scanner myScan = new Scanner(System.in); //instantiate scanner
        do {
            System.out.println("Hello and welcome! \n please enter your credentials...");
            String userCred = myScan.nextLine();

            if(ValidateUserClass.checkValid(userCred)){
                userFlag = true;
                System.out.printf("Thank you, %s!", userCred);
            }
            else{
                System.out.println("That is not correct. Please try again.");
            }
        } while(!userFlag);


    }
}