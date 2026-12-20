class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()) return false;
        int[] freqS = new int[26];
        int[] freqT = new int[26];
        
        for(char c: s.toCharArray()){
            freqS[c - 'a']++;
        }
        for(char c: t.toCharArray()){
            freqT[c - 'a']++;
        }
        boolean flag = true;
        for(int i = 0;i < freqS.length;i++){
            if(freqS[i] != freqT[i]){
                flag = false;
                break;
            }
        }
        return flag;
    }
}