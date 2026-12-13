import java.util.ArrayList;

public class ContainsElement {

    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);
        System.out.println("List = " + list);
        System.out.println(list.contains(1));
        System.out.println(list.contains(10));
    }
}
