public class CompareStrings {

    public static void main(String[] args) {
        String first = "Java";
        String second = "Java";
        String copy = new String("Java");
        // The == operator compares references. The equals method compares text.
        System.out.println("Same literal reference = " + (first == second));
        System.out.println("Same reference as copy = " + (first == copy));
        System.out.println("Same text as copy = " + first.equals(copy));
    }
}
