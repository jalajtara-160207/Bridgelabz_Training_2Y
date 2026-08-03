package Assignment_1;
import java.util.Scanner;
public class Question_9 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter First Number:-");
        double num1 = sc.nextDouble();
        System.out.print("Enter Second Number:-");
        double num2 = sc.nextDouble();
        System.out.print("Enter Third Number:-");
        double num3 = sc.nextDouble();
        double average = (num1 + num2 + num3) / 3;
        System.out.println("Average of Three Numbers is :- " + average);
    }
}
