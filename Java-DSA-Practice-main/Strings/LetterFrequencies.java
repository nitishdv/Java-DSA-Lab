public class LetterFrequencies {
    // Count each lowercase letter from a to z, including letters with zero occurrences.
    public static String countLetters(String str) {
        int[] counts = new int[26];
        for (char ch : str.toCharArray()) {
            counts[ch - 'a']++;
        }
        StringBuilder sb = new StringBuilder("");
        char c = 'a';
        for (int i : counts) {
            sb.append(c);
            sb.append(i);
            c++;
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        String word = "aabbc";
        System.out.println(countLetters(word));
    }
}
