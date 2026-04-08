import  java.util.Scanner;

void main() {
}
public class main {
    public static void Main(String[] args) {
        Registration registration = new Registration();
        registration.Register();

        Scanner scanner = new Scanner(System.in);
        System.out.println("log in now");
        System.out.println("Insert userName");
        String loginUser = scanner.nextLine();
        System.out.println("Insert Password");
        String loginPass = scanner.nextLine();

        login login = new login(registration.userName, registration.Password,
                registration.firstName, registration.lastName);
        System.out.println(login.loginUser(loginUser, loginPass));
    }
}




