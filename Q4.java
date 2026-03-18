package workshop;
import java.util.Scanner;

public class Q4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter age 1: ");
        int a = sc.nextInt();
        System.out.print("Enter age 2: ");
        int b = sc.nextInt();
        System.out.print("Enter age 3: ");
        int c = sc.nextInt();

        int oldest = Math.max(a, Math.max(b, c));
        int youngest = Math.min(a, Math.min(b, c));

        System.out.println("Oldest: " + oldest);
        System.out.println("Youngest: " + youngest);
    }
}
