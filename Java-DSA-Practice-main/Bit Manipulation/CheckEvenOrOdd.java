public class CheckEvenOrOdd {

    public static void printOddOrEven(int n) {
        // The last bit is zero for even numbers and one for odd numbers.
        int bitMask = 1;
        if ((n & bitMask) == 0) {
            System.out.println("The number " + n + " is even.");
        } else {
            System.out.println("The number " + n + " is odd.");
        }
    }

    public static void main(String[] args) {
        printOddOrEven(3);
        printOddOrEven(11);
        printOddOrEven(4);
    }
}
