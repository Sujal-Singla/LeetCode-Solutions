import java.util.*;

class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums); // Array sort kar do
        Set<List<Integer>> result = new HashSet<>(); // Duplicates yeh sambhalega
        int n = nums.length;

        for (int i = 0; i < n - 2; i++) {
            int left = i + 1;
            int right = n - 1;

            while (left < right) {
                int sum = nums[i] + nums[left] + nums[right];

                if (sum == 0) {
                    // Array pehle se sorted hai, toh triplet bhi sorted hi hoga!
                    result.add(Arrays.asList(nums[i], nums[left], nums[right]));
                    left++;
                    right--;
                } else if (sum < 0) {
                    left++;  // Sum chhota hai -> bada number lo
                } else {
                    right--; // Sum bada hai -> chhota number lo
                }
            }
        }
        return new ArrayList<>(result);
    }
}