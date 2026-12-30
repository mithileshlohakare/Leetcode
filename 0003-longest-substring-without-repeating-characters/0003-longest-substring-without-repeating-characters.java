class Solution {
    public int lengthOfLongestSubstring(String s) {
        int left = 0;
        int maxL = 0;
        HashSet<Character> charSt = new HashSet<>();

        for(int right = 0;right < s.length();right++){
            while(charSt.contains(s.charAt(right))){
                charSt.remove(s.charAt(left));
                left++;
            }
            charSt.add(s.charAt(right));
            maxL= Math.max(maxL,right - left + 1);

        }
        return maxL;
    }
}