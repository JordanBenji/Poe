import java.util.Scanner;
public class login {
Scanner scanner = new Scanner(System.in);
private String userName;
private String Password;
private String firstName;
private String lastName;

// Constructor
    public login(String Username, String Password, String firstName, String lastName) {
        this.userName= userName;
        this.Password= Password;
        this.firstName= firstName;
        this.lastName= lastName;
    }
    //Method to Attempt Login
    public String loginUser(String entereduserName, String enteredPassword){
        if(entereduserName.equals(this.userName)&&enteredPassword.equals(this.Password)){
            return "Welcome" + " "+ firstName+" "+lastName+" "+" Its good to see you back";
        }else{
            return "Username or Password is  incorrect. Please try again";
        }
    }
}
