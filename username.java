import java.util.Scanner;
public class username {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String username;
        System.out.println("Enter Username");
        username = sc.nextLine();
        System.out.println("Username is: "+ username);
    }
}