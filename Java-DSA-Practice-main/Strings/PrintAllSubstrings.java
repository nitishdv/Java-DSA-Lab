public class PrintAllSubstrings {

    static void printSubstrings(String str) {
        int n = str.length();
        for (int i = 0; i < n; i++) {
            String substring = "";
            for (int j = i; j < n; j++) {
                substring += str.charAt(j);
                System.out.println("Substring = " + substring);
            }
        }
    }

    public static void main(String[] args) {
        String str = "java";
        printSubstrings(str);
    }
}
