import java.util.ArrayList;

public class RemoveElement {

    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);
        System.out.println("Original list = " + list);
        list.remove(2);
        System.out.println("After removing the third value = " + list);
    }
}
