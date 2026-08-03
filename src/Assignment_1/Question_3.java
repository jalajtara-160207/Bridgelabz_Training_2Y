package Assignment_1;
import java.util.Scanner;
public class Question_3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter temperature in Celsius :- ");
        double c = sc.nextDouble();
        double f = (c*9/5)+32;
        System.out.println("The Temperature in Farenheit :- "+f);
        sc.close();
    }
}
