class Solution {
    public int removeDuplicates(int[] nums) {
        int k = 1; // Index 0 hamesha unique hai, agla unique index 1 par aayega

        for (int i = 1; i < nums.length; i++) {
            if (nums[i] != nums[i - 1]) {
                nums[k] = nums[i];
                k++;
            }
        }
        return k;
    }
}