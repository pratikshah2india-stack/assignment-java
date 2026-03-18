package workshop;
import java.util.Scanner;

public class Q3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter marks: ");
        double marks = sc.nextDouble();

        if (marks >= 40 && marks < 50) {
            System.out.println("Grade C");
        } else if (marks < 60) {
            System.out.println("Grade C+");
        } else if (marks < 70) {
            System.out.println("Grade B");
        } else if (marks < 80) {
            System.out.println("Grade B+");
        } else if (marks < 90) {
            System.out.println("Grade A");
        } else if (marks >= 90) {
            System.out.println("Grade A+");
        } else {
            System.out.println("Fail");
        }
    }
}
