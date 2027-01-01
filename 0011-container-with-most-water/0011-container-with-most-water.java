class Solution {
    public int maxArea(int[] height) {
        int left = 0;
        int n = height.length;
        int area = 0;
        int right = n - 1;
        while(left < right){
            int curr = Math.min(height[left],height[right]) * (right - left);
            area = Math.max(area,curr);
            if(height[left] < height[right]){
                left++;
            }else{
                right--;
            }

        }
        return area;
    }
}