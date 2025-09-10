import java.util.Scanner;
public class palindrome {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the String:");
        String s = sc.nextLine();
        int n = s.length();
        System.out.println("Number of characters = " + n);

        StringBuilder rev = new StringBuilder();

        for(int i=n-1; i>=0; i--){
            rev.append(s.charAt(i));
        }
        System.out.println("Reversed string = " + rev);

        String reverse = rev.toString();

        if(s.equals(reverse)){
            System.out.println("Palindrome");
        } else {
            System.out.println("Not Palindrome");
        }
    }
}