class Solution {
    public int pivotIndex(int[] nums) {
        int n = nums.length;
        for (int i = 0; i < n; i++) {
            int sumLeft = 0;
            int sumRight = 0;

            for (int j = 0; j < i; j++) {
                sumLeft += nums[j];
            }
            for (int k = i + 1; k < n; k++) {
                sumRight += nums[k];
            }

            if (sumLeft == sumRight) {
                return i;
            }
        }
        return -1;
    }
}