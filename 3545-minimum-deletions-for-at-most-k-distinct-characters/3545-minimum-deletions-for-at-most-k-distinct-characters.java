class Solution {
    public int minDeletion(String s, int k) {
        int []freq = new int[26];
        for(char ch : s.toCharArray()) {
            freq[ch-'a']++;
        }
        List<Integer> list = new ArrayList<>();
        for(int num : freq) {
            if(num != 0) {
                list.add(num);
            }
        }
        int n = list.size();
        if(n <= k) {
            return 0;
        }
        Collections.sort(list);
        int res = 0;
        for(int i=0;i<n-k;i++) {
            res += list.get(i);
        }
        return res;
    }
}