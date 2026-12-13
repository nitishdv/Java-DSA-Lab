import java.util.Scanner;

public class PrintDecreasing {

    public static void printDecreasing(int n) {
        if (n <= 0) return;
        if (n == 1) {
            System.out.println(n);
            return;
        }
        System.out.println(n + " ");
        printDecreasing(n - 1);
    }

    public static void main(String[] args) {
        System.out.print("Enter the number: ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        printDecreasing(n);
        sc.close();
    }
}
