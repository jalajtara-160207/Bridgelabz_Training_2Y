package Assignment_1;
import java.util.Scanner;
public class Question_7 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Length:- ");
        double length = sc.nextDouble();
        System.out.print("Enter Breadth:- ");
        double breadth = sc.nextDouble();
        double perimeter = 2 * (length + breadth);
        System.out.println("Perimeter of Rectangle = " + perimeter);
    }
}
