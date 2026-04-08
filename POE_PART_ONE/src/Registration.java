import java.lang.classfile.instruction.CharacterRange;
import java.util.Scanner;
import java.util.concurrent.Callable;



public class Registration {
    Scanner POE = new Scanner(System.in);

    public String userName;
    public String Password;
    public String PhoneNumber;
    public String firstName;
    public String lastName;

    public boolean checkUsername(String Username) {
        return Username.contains("_") && Username.indexOf("_") <= 5;
    }

    public boolean checkPassword(String Password) {
        if (Password.length() < 8) {
            return false;
        }
        boolean hasUpper = false;
        boolean hasLower = false;
        boolean hasDigit = false;
        boolean hasSpecial = false;
        for (char c :
                Password.toCharArray()) {
            if (Character.isDigit(c)) {
                hasDigit = true;
            } else if
            (Character.isUpperCase(c)) {
                hasUpper = true;
            } else if
            (Character.isLowerCase(c)) {
                hasLower = true;
            }

        } return hasDigit && hasLower && hasUpper;
    }
    public boolean checkphonenumber(String PhoneNumber){
        return PhoneNumber.matches("(\\+27|0)[0-9]{9}");
    }
    public void Register(){
        //Username
        do{
            System.out.println("Enter Username");
            userName=POE.nextLine();
            if(!checkUsername(userName)){
                System.out.println("Invalid Username. Please retry");
            }
        }while(!checkUsername(userName));
//Phone Number
        do{
            System.out.println("Enter Phone Number");
            PhoneNumber=POE.nextLine();
            if(!checkphonenumber(PhoneNumber)){
                System.out.println("Invalid Phone Number. Please retry");
            }
        }while(!checkphonenumber(PhoneNumber));

        //Password
        while(true){
            System.out.println("Enter your password");
            Password=POE.nextLine();
            if (checkPassword(Password)){
                break;
            }
            else{
                System.out.println("Incorrect password.");
                System.out.println("Password should a Capital letter, Special character or digit.");
            }
        }
        System.out.println("Registration Successful.");
    }
}