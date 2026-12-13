import java.util.HashSet;

public class HashSetOperations {

    public static void main(String[] args) {
        HashSet<Integer> set = new HashSet<>();
        set.add(1);
        set.add(2);
        set.add(4);
        set.add(1);
        set.add(2);
        System.out.println(set);
        System.out.println(set.size());
        set.remove(2);
        if (set.contains(2)) {
            System.out.println("Object exists!");
        } else {
            System.out.println("Item absent.");
        }
        System.out.println(set.isEmpty());
    }
}
