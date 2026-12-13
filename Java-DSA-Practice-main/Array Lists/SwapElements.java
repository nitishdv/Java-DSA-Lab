import java.util.ArrayList;

public class SwapElements {

    public static void swap(ArrayList<Integer> list, int firstIndex, int secondIndex) {
        int temp = list.get(firstIndex);
        list.set(firstIndex, list.get(secondIndex));
        list.set(secondIndex, temp);
    }

    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(2);
        list.add(5);
        list.add(9);
        list.add(3);
        list.add(6);
        System.out.println(list);
        System.out.println("After swapping two elements");
        swap(list, 1, 3);
        System.out.println(list);
    }
}
