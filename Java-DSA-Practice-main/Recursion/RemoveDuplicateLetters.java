public class RemoveDuplicateLetters {
    // The input contains lowercase letters from a to z.
    public static void removeDuplicates(
            String str, int index, StringBuilder result, boolean[] seen) {
        if (index == str.length()) {
            System.out.println(result);
            return;
        }
        char letter = str.charAt(index);
        if (!seen[letter - 'a']) {
            seen[letter - 'a'] = true;
            result.append(letter);
        }
        removeDuplicates(str, index + 1, result, seen);
    }

    public static void main(String[] args) {
        String str = "programming";
        removeDuplicates(str, 0, new StringBuilder(""), new boolean[26]);
    }
}
