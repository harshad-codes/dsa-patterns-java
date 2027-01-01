import java.util.HashMap;

public class CountPairs {
    static int countPairs(int[] arr, int target) {
        int pairs = 0;
        HashMap <Integer,Integer> freq = new HashMap<>();
        for(int i=0;i<arr.length;i++){
            int needed = target - arr[i];
            pairs += freq.getOrDefault(needed,0);
            freq.put(arr[i],freq.getOrDefault(arr[i],0)+1);
        }
        return pairs;
    }

    public static void main(String[] args) {
        System.out.println(countPairs(new int[]{1, 5, 7, -1, 5}, 6)); // 3
        System.out.println(countPairs(new int[]{3, 3, 3}, 6));       // 3
        System.out.println(countPairs(new int[]{1, 2, 3}, 7));       // 0
        System.out.println(countPairs(new int[]{3}, 6));             // 0
        System.out.println(countPairs(new int[]{1, 1, 1, 1}, 2));
        System.out.println(countPairs(new int[]{1, 1, 5}, 6)); // 2    // 6
    }
}