package Assignment_1;
import java.util.Scanner;
public class Question_10 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Distance in Kilometers:- ");
        double kilometer = sc.nextDouble();
        double meter = kilometer * 1000;
        System.out.println("Distance in Meter :- " + meter);

    }
}
