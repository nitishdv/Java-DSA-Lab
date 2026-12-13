import java.util.HashSet;

public class IterateHashSet {

    public static void main(String[] args) {
        HashSet<String> cities = new HashSet<>();
        cities.add("Delhi");
        cities.add("Kolkata");
        cities.add("Mumbai");
        cities.add("Lahore");
        for (String city : cities) {
            System.out.println(city);
        }
    }
}
