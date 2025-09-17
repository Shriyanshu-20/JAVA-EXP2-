import java.util.Scanner;

public class quadraticequation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a: ");
        double a = sc.nextDouble();
        System.out.print("Enter b: ");
        double b = sc.nextDouble();
        System.out.print("Enter c: ");
        double c = sc.nextDouble();

        double d = b * b - 4 * a * c; // Discriminant

        if (d > 0) { // 2 real roots
            double r1 = (-b + Math.sqrt(d)) / (2 * a);
            double r2 = (-b - Math.sqrt(d)) / (2 * a);
            System.out.println("Roots are: " + r1 + " and " + r2);
        } 
        else if (d == 0) { // 1 real root
            double r = -b / (2 * a);
            System.out.println("Both roots are same: " + r);
        } 
        else { // Complex roots
            System.out.println("Roots are not real");
        }

        // Extra print for name and roll number
        System.out.println("shriyanshu kashyap");
        System.out.println("24csu194");

        sc.close(); // Scanner ko close karna best practice hai
    }
}
