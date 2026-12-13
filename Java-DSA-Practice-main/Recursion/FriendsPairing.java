public class FriendsPairing {

    public static int countPairings(int n) {
        if (n < 0) throw new IllegalArgumentException("n must be nonnegative.");
        if (n == 0) return 1;
        if (n == 1 || n == 2) {
            return n;
        }

        // One friend can stay single or pair with any of the other n - 1 friends.
        int single = countPairings(n - 1);
        int remainingPairs = countPairings(n - 2);
        int paired = (n - 1) * remainingPairs;
        return single + paired;
    }

    public static void main(String[] args) {
        System.out.println(countPairings(3));
    }
}
