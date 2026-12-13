import java.util.TreeSet;

public class TreeSetOrder {

    public static void main(String[] args) {
        TreeSet<String> ts = new TreeSet<>();
        ts.add("bottle");
        ts.add("phone");
        ts.add("soap");
        ts.add("apple");
        ts.add("mac");
        for (String obj : ts) {
            System.out.println(obj);
        }
    }
}
