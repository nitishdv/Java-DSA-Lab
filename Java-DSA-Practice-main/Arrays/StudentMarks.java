import java.util.Scanner;

public class StudentMarks {

    public static void main(String[] args) {
        int[] marks = new int[3];
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the physics, chemistry and maths marks out of 100.");
        marks[0] = sc.nextInt();
        marks[1] = sc.nextInt();
        marks[2] = sc.nextInt();
        System.out.println("Physics = " + marks[0]);
        System.out.println("Chemistry = " + marks[1]);
        System.out.println("Maths = " + marks[2]);
        double percentage = (marks[0] + marks[1] + marks[2]) / 3.0;
        System.out.printf("Average mark = %.2f%%%n", percentage);
        sc.close();
    }
}
