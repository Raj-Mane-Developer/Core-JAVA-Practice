package core_java_2_practicee;
import java.util.Arrays; 
import java.util.Scanner;

public class TriangleClassifier {

    public static String classifyTriangle(double a, double b, double c) {
        double[] sides = {a, b, c};
        Arrays.sort(sides);
        double x = sides[0], y = sides[1], z = sides[2];

        // Validate triangle inequality
        if (x + y <= z) {
            return "Not a valid triangle";
        }

        String sideType;
        if (a == b && b == c) {
            sideType = "Equilateral";
        } else if (a == b || b == c || a == c) {
            sideType = "Isosceles";
        } else {
            sideType = "Scalene";
        }

        boolean isRight = Math.abs(x * x + y * y - z * z) < 1e-9;

        if (isRight) {
            return sideType + ", Right-angled";
        } else {
            return sideType;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter three sides of the triangle (space-separated):");
        double a = scanner.nextDouble();
        double b = scanner.nextDouble();
        double c = scanner.nextDouble();

        String result = classifyTriangle(a, b, c);
        System.out.println("Triangle type: " + result);

        scanner.close();
    }
}

