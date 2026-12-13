import java.util.HashMap;

public class HashMapOperations {

    public static void main(String[] args) {
        HashMap<String, Integer> hm = new HashMap<>();
        hm.put("India", 120);
        hm.put("China", 150);
        hm.put("US", 50);
        System.out.println(hm);
        int value = hm.get("India");
        System.out.println("Value for India = " + value);
        System.out.println("Missing key with default value = " + hm.getOrDefault("Japan", 0));
        System.out.println("Contains China = " + hm.containsKey("China"));
        System.out.println("Contains Russia = " + hm.containsKey("Russia"));
        System.out.println("Removed value = " + hm.remove("China"));
        System.out.println(hm);
        System.out.println("Map size = " + hm.size());
        hm.clear();
        System.out.println("Empty after clearing = " + hm.isEmpty());
    }
}
