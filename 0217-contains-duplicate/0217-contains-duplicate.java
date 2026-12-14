class Solution {
    public boolean containsDuplicate(int[] nums) {
        HashMap<Integer, Integer> res = new HashMap<>();
        boolean a = false;
        for (int i = 0; i < nums.length; i++) {
            if (res.containsKey(nums[i])) {
                a = true;
                break;
            } else {
                res.put(nums[i], 1);
            }
        }
        return a;
    }
}