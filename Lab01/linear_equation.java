import java.util.Scanner;

public class linear_equation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // First-degree equation: ax + b = 0
        System.out.println("Solve first-degree equation: ax + b = 0");
        System.out.print("Enter a: ");
        double a = sc.nextDouble();
        System.out.print("Enter b: ");
        double b = sc.nextDouble();

        if (a == 0) {
            if (b == 0) {
                System.out.println("Infinite solutions (all x satisfy 0x + 0 = 0)");
            } else {
                System.out.println("No solution (0x + b = 0, b ≠ 0)");
            }
        } else {
            double x = -b / a;
            System.out.println("Unique solution: x = " + x);
        }

        // System of two first-degree equations
        System.out.println("\nSolve system of equations:");
        System.out.println("a11*x1 + a12*x2 = b1");
        System.out.println("a21*x1 + a22*x2 = b2");
        System.out.print("Enter a11: ");
        double a11 = sc.nextDouble();
        System.out.print("Enter a12: ");
        double a12 = sc.nextDouble();
        System.out.print("Enter b1: ");
        double b1 = sc.nextDouble();
        System.out.print("Enter a21: ");
        double a21 = sc.nextDouble();
        System.out.print("Enter a22: ");
        double a22 = sc.nextDouble();
        System.out.print("Enter b2: ");
        double b2 = sc.nextDouble();

        double D = a11 * a22 - a21 * a12;
        double D1 = b1 * a22 - b2 * a12;
        double D2 = a11 * b2 - a21 * b1;

        if (D == 0) {
            if (D1 == 0 && D2 == 0) {
                System.out.println("Infinite solutions (the equations are dependent)");
            } else {
                System.out.println("No solution (the equations are inconsistent)");
            }
        } else {
            double x1 = D1 / D;
            double x2 = D2 / D;
            System.out.println("Unique solution:");
            System.out.println("x1 = " + x1);
            System.out.println("x2 = " + x2);
        }

        // Second-degree equation: ax^2 + bx + c = 0
        System.out.println("\nSolve second-degree equation: ax^2 + bx + c = 0");
        System.out.print("Enter a: ");
        double qa = sc.nextDouble();
        System.out.print("Enter b: ");
        double qb = sc.nextDouble();
        System.out.print("Enter c: ");
        double qc = sc.nextDouble();

        if (qa == 0) {
            // Reduce to first-degree equation
            if (qb == 0) {
                if (qc == 0) {
                    System.out.println("Infinite solutions (all x satisfy 0 = 0)");
                } else {
                    System.out.println("No solution (0x + c = 0, c ≠ 0)");
                }
            } else {
                double x = -qc / qb;
                System.out.println("Linear equation, unique solution: x = " + x);
            }
        } else {
            double delta = qb * qb - 4 * qa * qc;
            if (delta < 0) {
                System.out.println("No real root (delta < 0)");
            } else if (delta == 0) {
                double x = -qb / (2 * qa);
                System.out.println("Double root: x = " + x);
            } else {
                double x1 = (-qb + Math.sqrt(delta)) / (2 * qa);
                double x2 = (-qb - Math.sqrt(delta)) / (2 * qa);
                System.out.println("Two distinct real roots:");
                System.out.println("x1 = " + x1);
                System.out.println("x2 = " + x2);
            }
        }

        sc.close();
    }
}
