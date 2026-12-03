class Solution {
    public int characterReplacement(String s, int k) {
        int n = s.length();
        int []freq = new int[26];
        int res = 0;
        int max = 0;
        int left = 0;
        int right = 0;
        while(right < n) {
            int idx = s.charAt(right)-'A';
            freq[idx]++;
            max = Math.max(max,freq[idx]);
            if(right-left+1-max > k) {
                freq[s.charAt(left)-'A']--;
                left++;
            }
            res = Math.max(right-left+1,max);
            right++;
        }
        return res;
    }
}