package core_java_2_practicee;
import java.util.Scanner;
public class FibonacciSeries {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("How many terms?");
        int n = scan.nextInt();
        int first = 0, second = 1;
        for (int i = 1; i <= n; i++) {
            System.out.println(first);
            int next = first + second;
            first = second;
            second = next;
        }
    }
}
