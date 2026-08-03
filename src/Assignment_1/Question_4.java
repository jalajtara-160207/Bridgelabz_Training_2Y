package Assignment_1;
import java.util.Scanner;

public class Question_4 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Radius of Circle:- ");
        int r = sc.nextInt();
        int area = (int) (3.14*r*r);
        System.out.println("The Area of Circle :- "+area);
    }
}
