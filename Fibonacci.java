import java.util.Scanner;

public class Fibonacci {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter terms: ");
        int n = sc.nextInt();

        int a = 0, b = 1;

        System.out.print(a + " " + b);

        for (int i = 3; i <= n; i++) {
            int c = a + b;
            System.out.print(" " + c);
            a = b;
            b = c;
        }

        // Naam aur roll number print karna
        System.out.println();
        System.out.println("SHRIYANSHU KASHYAP");
        System.out.println("24CSU194");

        sc.close();
    }
}
