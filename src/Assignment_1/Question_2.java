package Assignment_1;
import java.util.Scanner;
public class Question_2
{
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter First Number :- ");
        int first = sc.nextInt();
        System.out.print("Enter Second Number :- ");
        int second = sc.nextInt();
        int sum = first + second;
        System.out.print("The Sum of two Numbers :- "+sum);
    }
}
