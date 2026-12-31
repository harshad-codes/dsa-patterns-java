import java.util.Arrays;
import java.util.HashMap;

public class PairFinder {
    static int[] pairFinder(int[] arr, int target) {
        HashMap<Integer,Integer> lastSeen = new HashMap<>();
        for(int i=0;i<arr.length;i++){
            int needed = target - arr[i];
            if(lastSeen.containsKey(needed)){
                return new int[]{lastSeen.get(needed),i};
            }
            lastSeen.put(arr[i],i);
        }
        return new int[0];
    }

    static void check(int[] arr, int target, int[] expected) {
        int[] actual = pairFinder(arr, target);
        System.out.println(
            (Arrays.equals(actual, expected) ? "PASS" : "FAIL")
            + " expected=" + Arrays.toString(expected)
            + " actual=" + Arrays.toString(actual)
        );
    }

    public static void main(String[] args) {
        check(new int[]{2, 7, 11, 15}, 9, new int[]{0, 1});
        check(new int[]{2, 11, 7}, 9, new int[]{0, 2});
        check(new int[]{3, 2, 4}, 6, new int[]{1, 2});
        check(new int[]{3, 3}, 6, new int[]{0, 1});
        check(new int[]{1, 2, 3}, 7, new int[0]);
    }
}