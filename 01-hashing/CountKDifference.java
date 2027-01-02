import java.util.HashMap;

public class CountKDifference {
    static int countKDifference(int[] nums, int k) {
        int pairs = 0;
        HashMap <Integer,Integer> freq = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            if(k==0){
                pairs += freq.getOrDefault(nums[i]+k,0);
            }
            else{
                pairs += freq.getOrDefault(nums[i]+k,0) + freq.getOrDefault(nums[i]-k,0);
            }
            freq.put(nums[i],freq.getOrDefault(nums[i],0)+1);
        }
        return pairs;
    }

    public static void main(String[] args) {
        System.out.println(countKDifference(new int[]{1, 2, 2, 1}, 1)); // 4
        System.out.println(countKDifference(new int[]{1, 3}, 3)); // 0
        System.out.println(countKDifference(new int[]{3, 2, 1, 5, 4}, 2)); // 3
        System.out.println(countKDifference(new int[]{1, 1, 1}, 0)); // 3
    }
}