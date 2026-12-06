class Solution {
    public long minimumTime(int[] time, int totalTrips) {
        int max = 0;
        for(int t : time) {
            max = Math.max(max,t);
        }
        long high = 1L*max*totalTrips;
        long low = 0;
        long res = high;
        while(low <= high) {
            long mid = low+(high-low)/2;
            if(isValid(time,mid,totalTrips)) {
                res = mid;
                high = mid-1;
            }
            else {
                low = mid+1;
            }
        }
        return res;
    }
    public boolean isValid(int []time,long mid,int totalTrips) {
        long count = 0;
        for(int t : time) {
            count += (mid/t);
            if(totalTrips <= count) {
                return true;
            }
        }
        return false;
    }
}