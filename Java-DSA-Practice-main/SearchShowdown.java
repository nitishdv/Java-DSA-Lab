import java.util.*;

public class SearchShowdown {
    private static void report(String name, int[] values, List<Integer> path, int result) {
        System.out.printf("%-7s | %d probes | %s%n", name, path.size(),
                result < 0 ? "absent" : "found at index " + result);
        StringJoiner steps = new StringJoiner(" -> ");
        for (int i : path) steps.add("[" + i + "]=" + values[i]);
        System.out.println("          " + steps);
    }

    public static void main(String[] args) {
        if (args.length == 0) args = new String[]{"12", "2", "5", "6", "7", "12", "66"};
        if (args.length < 2) {
            System.err.println("Usage: java SearchShowdown TARGET VALUE [VALUE ...]");
            return;
        }
        int key;
        int[] values = new int[args.length - 1];
        try {
            key = Integer.parseInt(args[0]);
            for (int i = 0; i < values.length; i++) {
                values[i] = Integer.parseInt(args[i + 1]);
                if (i > 0 && values[i] < values[i - 1]) {
                    System.err.println("Use ascending values. Binary search needs sorted input.");
                    return;
                }
            }
        } catch (NumberFormatException e) {
            System.err.println("Use whole numbers in the 32-bit signed integer range.");
            return;
        }

        System.out.println("SEARCH SHOWDOWN  /  Find " + key + " in " + Arrays.toString(values));
        List<Integer> linear = new ArrayList<>();
        List<Integer> binary = new ArrayList<>();
        int first = LinearSearch.linearSearch(values, values.length, key, linear::add);
        int hit = IterativeBinarySearch.binarySearch(values, key, binary::add);
        if (System.console() != null) {
            String guess = System.console().readLine("Predict the probe counts (linear binary), or press Enter: ");
            if (guess != null && !guess.trim().isEmpty()) {
                boolean correct = guess.trim().replaceAll("\\s+", " ").equals(linear.size() + " " + binary.size());
                System.out.println(correct ? "Both correct!" : "Compare your prediction with the paths below.");
            }
        }
        report("Linear", values, linear, first);
        report("Binary", values, binary, hit);
        int gap = linear.size() - binary.size();
        if (gap == 0) System.out.println("Tie on this input.");
        else System.out.printf("%s saved %d probe%s on this input.%n",
                gap > 0 ? "Binary" : "Linear", Math.abs(gap), Math.abs(gap) == 1 ? "" : "s");
        if (first != hit) System.out.println("Duplicates: linear stops at the first match. Binary can hit any match.");
    }
}
