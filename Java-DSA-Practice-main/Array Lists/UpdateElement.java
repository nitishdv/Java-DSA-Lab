import java.util.ArrayList;

public class UpdateElement {

    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);
        System.out.println("Original list = " + list);
        list.set(2, 100);
        System.out.println("After replacing the third value = " + list);
    }
}
