import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class A2practical {

    public static void main(String[] args) {
        // Part (c) and (d): Testing for bias with N=3 over 60,000 runs
        System.out.println("Testing Biased Shuffle:");
        testShuffleMethod("biased");

        System.out.println("\nTesting Unbiased Shuffle (Fisher-Yates):");
        testShuffleMethod("unbiased");
    }

    /**
     * slowshuffle: Improved "very bad" method.
     * Uses an auxiliary boolean array to track used numbers.
     */
    public static int[] slowshuffle(int N) {
        int[] shuffled = new int[N];
        boolean[] isNotPresent = new boolean[N + 1];
        Arrays.fill(isNotPresent, true);

        int count = 0;
        while (count < N - 1) {
            int r = (int) (Math.random() * N) + 1;
            if (isNotPresent[r]) {
                shuffled[count] = r;
                isNotPresent[r] = false;
                count++;
            }
        }

        // Efficiently find the last remaining number
        for (int i = 1; i <= N; i++) {
            if (isNotPresent[i]) {
                shuffled[N - 1] = i;
                break;
            }
        }
        return shuffled;
    }

    /**
     * biasedshuffle: Swaps every index i with a random index 0..N-1.
     */
    public static int[] biasedshuffle(int N) {
        int[] shuffled = new int[N];
        for (int i = 0; i < N; i++) shuffled[i] = i + 1;

        for (int i = 0; i < N; i++) {
            int r = (int) (Math.random() * N); // Range [0..N-1]
            int temp = shuffled[i];
            shuffled[i] = shuffled[r];
            shuffled[r] = temp;
        }
        return shuffled;
    }

    /**
     * shuffle (unbiased): Fisher-Yates algorithm.
     * Swaps current index i with a random index in range [i..N-1].
     */
    public static int[] shuffle(int N) {
        int[] B = new int[N];
        for (int i = 0; i < N; i++) B[i] = i + 1;

        for (int i = 0; i < N; i++) {
            // Generate r in range [i..N-1]
            int r = i + (int) (Math.random() * (N - i));
            int temp = B[i];
            B[i] = B[r];
            B[r] = temp;
        }
        return B;
    }

    /**
     * Counts occurrences of permutations to prove/disprove bias.
     */
    public static void testShuffleMethod(String type) {
        Map<String, Integer> counts = new HashMap<>();
        int trials = 60000;
        int N = 3;

        for (int i = 0; i < trials; i++) {
            int[] result;
            if (type.equals("biased")) {
                result = biasedshuffle(N);
            } else {
                result = shuffle(N);
            }

            String key = "";
            for (int num : result) key += num;

            counts.put(key, counts.getOrDefault(key, 0) + 1);
        }

        for (String key : counts.keySet()) {
            System.out.println(key + ": " + counts.get(key));
        }
    }
}