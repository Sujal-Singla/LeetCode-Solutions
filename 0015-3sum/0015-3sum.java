import java.util.*;

class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(nums); // Step 1: Array sort karo — O(n log n)
        int n = nums.length;

        for (int i = 0; i < n - 2; i++) {
            // Agar current number positive hai, toh aage sum 0 nahi ban sakta
            if (nums[i] > 0) break;

            // i ke duplicates skip karo
            if (i > 0 && nums[i] == nums[i - 1]) continue;

            int left = i + 1;
            int right = n - 1;

            while (left < right) {
                int sum = nums[i] + nums[left] + nums[right];

                if (sum < 0) {
                    left++;  // Bada number chahiye
                } else if (sum > 0) {
                    right--; // Chhota number chahiye
                } else {
                    // Triplet mil gaya!
                    result.add(Arrays.asList(nums[i], nums[left], nums[right]));

                    // left aur right ke duplicates skip karo
                    while (left < right && nums[left] == nums[left + 1]) left++;
                    while (left < right && nums[right] == nums[right - 1]) right--;

                    // Naye unique elements par move karo
                    left++;
                    right--;
                }
            }
        }
        return result;
    }
}