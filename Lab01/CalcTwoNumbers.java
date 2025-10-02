import javax.swing.JOptionPane;

public class CalcTwoNumbers {
    public static void main(String[] args) {
        String strNum1 = JOptionPane.showInputDialog("Enter the first number:");
        String strNum2 = JOptionPane.showInputDialog("Enter the second number:");

        double num1 = Double.parseDouble(strNum1);
        double num2 = Double.parseDouble(strNum2);

        double sum = num1 + num2;
        double diff = num1 - num2;
        double prod = num1 * num2;
        String quotient;

        if (num2 != 0) {
            quotient = String.valueOf(num1 / num2);
        } else {
            quotient = "Undefined (divisor is zero)";
        }

        String message = "Sum: " + sum +
                         "\nDifference: " + diff +
                         "\nProduct: " + prod +
                         "\nQuotient: " + quotient;

        JOptionPane.showMessageDialog(null, message);
        System.exit(0);
    }
}