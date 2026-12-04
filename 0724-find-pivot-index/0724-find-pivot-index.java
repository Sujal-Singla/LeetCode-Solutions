class Solution {
    public int pivotIndex(int[] nums) {
        int totalSum = 0;
        for (int num : nums) { // Pass 1: O(n)
            totalSum += num;
        }

        int leftSum = 0;
        for (int i = 0; i < nums.length; i++) { // Pass 2: O(n)
            int rightSum = totalSum - leftSum - nums[i];
            if (leftSum == rightSum) {
                return i;
            }
            leftSum += nums[i];
        }

        return -1;
    }
}