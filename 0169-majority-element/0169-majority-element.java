class Solution {
    public int majorityElement(int[] nums) {
        int n= nums. length;
        int mid = n/2;
        Arrays.sort(nums);
        return nums[mid];
    }
}