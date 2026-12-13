import java.util.HashMap;

public class FindTravelRoute {
    // The starting city has no incoming ticket.
    public static String findStart(HashMap<String, String> map) {
        HashMap<String, String> revmap = new HashMap<>();
        for (String key : map.keySet()) {
            revmap.put(map.get(key), key);
        }
        for (String key : map.keySet()) {
            if (!revmap.containsKey(key)) {
                return key;
            }
        }
        return null;
    }

    public static void main(String[] args) {
        HashMap<String, String> map = new HashMap<>();
        map.put("Chennai", "Bengaluru");
        map.put("Mumbai", "Delhi");
        map.put("Goa", "Chennai");
        map.put("Delhi", "Goa");
        String start = findStart(map);
        System.out.print(start);
        for (int i = 0; i < map.size(); i++) {
            System.out.print(" -> " + map.get(start));
            start = map.get(start);
        }
        System.out.println();
    }
}
