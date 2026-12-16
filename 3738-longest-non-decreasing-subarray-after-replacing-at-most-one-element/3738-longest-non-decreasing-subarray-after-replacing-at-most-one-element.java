class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        if(n < 3) {
            return n;
        }
        int []pre = new int[n];
        pre[0] = 1;
        int res = 1;
        for(int i=1;i<n;i++) {
            if(nums[i] >= nums[i-1]) {
                pre[i] = pre[i-1]+1;
            }
            else {
                pre[i] = 1;
            }
            res = Math.max(res,pre[i]);
        }
        int []suf = new int[n];
        suf[n-1] = 1;
        for(int i=n-2;i>=0;i--) {
            if(nums[i] <= nums[i+1]) {
                suf[i] = suf[i+1]+1;
            }
            else {
                suf[i] = 1;
            }
            res = Math.max(res,suf[i]);
        }
        res = Math.max(res,suf[1]+1);
        res = Math.max(res,pre[n-2]+1);
        for(int i=1;i<n-1;i++) {
            if(nums[i-1] <= nums[i+1]) {
                res = Math.max(res,pre[i-1]+1+suf[i+1]);
            }
            res = Math.max(res,pre[i-1]+1);
            res = Math.max(res,suf[i+1]+1);
        }
        return res;
    }
}