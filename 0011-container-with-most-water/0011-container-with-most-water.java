class Solution {
    public int maxArea(int[] height) {
       int n = height.length;
       int width = n-1;
       int i = 0;
       int max = Integer.MIN_VALUE;
       int j = n-1;
       while(i<j){
        int quant = 0;
        if(height[i] < height[j]){
            quant = height[i]*width;
            i++;
            width--;
        }else{
            quant = height[j]*width;
            j--;
            width--;
        }
        max = Math.max(max, quant);
       }
     return max;
    }
}