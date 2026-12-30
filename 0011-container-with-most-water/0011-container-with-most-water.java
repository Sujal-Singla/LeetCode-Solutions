class Solution {
    public int maxArea(int[] height) {
        int i = 0;
        int j = height.length - 1;
        int max = 0;

        while (i < j) {
            int width = j - i;
            int area;

            if (height[i] < height[j]) {
                area = height[i] * width;
                i++;
            } else {
                area = height[j] * width;
                j--;
            }
            max = Math.max(max, area);
        }
        return max;
    }
}