public class CapitalizeWords {

    public static String capitalizeWords(String str) {
        StringBuilder result = new StringBuilder();
        boolean startOfWord = true;
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (startOfWord) ch = Character.toUpperCase(ch);
            result.append(ch);
            startOfWord = Character.isWhitespace(ch);
        }
        return result.toString();
    }

    public static void main(String[] args) {
        String str = "learning java one day at a time";
        System.out.println(capitalizeWords(str));
    }
}
