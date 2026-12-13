import java.util.HashMap;
import java.util.Set;

public class IterateHashMap {

    public static void main(String[] args) {
        HashMap<String, Integer> hm = new HashMap<>();
        hm.put("India", 100);
        hm.put("Nepal", 40);
        hm.put("UK", 70);
        hm.put("China", 150);
        hm.put("USA", 80);
        Set<String> keys = hm.keySet();
        System.out.println(keys);
        for (String k : keys) {
            System.out.println("key: " + k + "," + " value:" + hm.get(k));
        }
    }
}
