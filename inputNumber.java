import com.npru.se.Hello;
import java.util.Scanner;

public class inputNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter the Number: ");
        int num = sc.nextInt();
        
        System.out.println("Your number is: " +num);

        sc.close();

        Hello greet = new Hello();
        greet.greeting();
        greet.greetingThailand();
        greet.greetingVietnam();
        greet.greetingLaos();
        String resultJapan = greet.greetingJapan();
        IO.print(resultJapan);
    }
}
