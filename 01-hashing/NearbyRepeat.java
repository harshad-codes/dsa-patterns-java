import java.util.HashMap;

public class NearbyRepeat {
    // Day 1: Nearby Repeat (LeetCode: Contains Duplicate II)
    // Pattern: HashMap storing value -> latest index
    // Order: check -> compare distance -> update latest index
    // Time: O(n), Space: O(n)
    static boolean nearbyRepeat(int[] arr, int k) {
        HashMap <Integer,Integer> lastseen = new HashMap<>();
        for(int i=0;i<arr.length;i++){
            if(lastseen.containsKey(arr[i])){
                if(i - lastseen.get(arr[i]) <= k){
                    return true;
                }
            }
            lastseen.put(arr[i],i);
        }
        return false;
    }

    private static void check(int[] arr, int k, boolean expected) {
        boolean actual = nearbyRepeat(arr, k);
        System.out.println((actual == expected ? "PASS" : "FAIL")
                + " expected=" + expected + " actual=" + actual);
    }

    public static void main(String[] args) {
        check(new int[]{1, 2, 3, 1}, 3, true);
        check(new int[]{1, 2, 3, 1, 2, 3}, 2, false);
        check(new int[]{5, 5}, 1, true);
        check(new int[]{1, 2, 3, 1, 1}, 1, true);
    }
}
