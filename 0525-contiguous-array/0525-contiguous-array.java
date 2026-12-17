class Solution {
    public int findMaxLength(int[] nums) {
        HashMap<Integer,Integer> mpp= new HashMap<>();

        mpp.put(0,-1);
        int ps = 0;
        int maxlen = 0;

        for(int i = 0;i < nums.length;i++){
            if(nums[i] == 0){
                ps += -1;
            }else{
                ps += 1;
            }

            if(mpp.containsKey(ps)){
                maxlen = Math.max(maxlen, i - mpp.get(ps));
            }else{
                mpp.put(ps,i);
            }
        }
        return maxlen;
    }
}