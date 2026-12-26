class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int []freq = new int[100];
        for(int i=0;i<bulbs.size();i++)
            {
                freq[bulbs.get(i)-1]++;
            }
        List<Integer> res = new ArrayList<>();
        for(int i=0;i<100;i++)
            {
                if(freq[i] != 0 && freq[i]%2 == 1)
                    res.add(i+1);
            }
        return res;
    }
}