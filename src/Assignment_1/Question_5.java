package Assignment_1;
import  java.util.Scanner;

public class Question_5 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the radius of Cylinder :-");
        int r =  sc.nextInt();
        System.out.println("Enter the height of Cylinder :-");
        int h =  sc.nextInt();
        double volume = Math.PI*r*r*h;
        System.out.println("The Volume of Cylinder :- "+volume);
    }
}
