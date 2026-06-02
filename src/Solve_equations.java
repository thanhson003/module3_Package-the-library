public class Solve_equations {
    public static void main(String[] args) {
        System.out.println(solveEquation(1, -3, 2));
        System.out.println(solveEquation(1, 2, 1));
        System.out.println(solveEquation(1, 5, 6));
        System.out.println(solveEquation(1, 2, 3));
    }

    public static double solveEquation(int firstNumber, int secondNumber, int thirdNumber) {
        double a = firstNumber;
        double b = secondNumber;
        double c = thirdNumber;

        if (a == 0) {
            if (b == 0) {
                return c;
            }
            return -c / b;
        }

        double delta = (b * b) - (4 * a * c);
        if (delta < 0) {
            return Double.NaN;
        } else if (delta == 0) {
            return -b / (2 * a);
        } else {
            double x1 = (-b + Math.sqrt(delta)) / (2 * a);
            double x2 = (-b - Math.sqrt(delta)) / (2 * a);
            return Math.min(x1, x2);
        }
    }
}
