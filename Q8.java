package workshop;
import java.util.Scanner;

public class Q8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double p, c, b, m, cs;

        System.out.print("Physics: ");
        p = sc.nextDouble();
        System.out.print("Chemistry: ");
        c = sc.nextDouble();
        System.out.print("Biology: ");
        b = sc.nextDouble();
        System.out.print("Math: ");
        m = sc.nextDouble();
        System.out.print("Computer: ");
        cs = sc.nextDouble();

        double percentage = (p + c + b + m + cs) / 5;
        System.out.println("Percentage: " + percentage);

        if (percentage >= 90) {
            System.out.println("Grade A");
        } else if (percentage >= 80) {
            System.out.println("Grade B");
        } else if (percentage >= 70) {
            System.out.println("Grade C");
        } else if (percentage >= 60) {
            System.out.println("Grade D");
        } else if (percentage >= 40) {
            System.out.println("Grade E");
        } else {
            System.out.println("Grade F");
        }
    }
}
