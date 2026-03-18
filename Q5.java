package workshop;
import java.util.Scanner;

public class Q5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Medical cause? (y/n): ");
        char ch = sc.next().charAt(0);

        if (ch == 'y' || ch == 'Y') {
            System.out.println("You are not allowed to sit in exam");
        } else {
            System.out.println("You can sit in exam");
        }
    }
}
