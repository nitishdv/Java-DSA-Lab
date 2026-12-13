import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.TreeMap;

public class CompareMapOrder {

    public static void main(String[] args) {
        // LinkedHashMap preserves insertion order. HashMap makes no ordering guarantee.
        LinkedHashMap<String, Integer> lhm = new LinkedHashMap<>();
        lhm.put("India", 100);
        lhm.put("Australia", 160);
        lhm.put("England", 60);
        HashMap<String, Integer> hm = new HashMap<>();
        hm.put("India", 100);
        hm.put("Australia", 160);
        hm.put("England", 60);
        // TreeMap orders its entries by key.
        TreeMap<String, Integer> thm = new TreeMap<>();
        thm.put("India", 100);
        thm.put("Australia", 160);
        thm.put("England", 60);
        System.out.println("LinkedHashMap = " + lhm);
        System.out.println("HashMap = " + hm);
        System.out.println("TreeMap = " + thm);
    }
}
