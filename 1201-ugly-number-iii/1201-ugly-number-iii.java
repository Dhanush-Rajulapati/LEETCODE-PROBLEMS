class Solution {
    long ab;
    long bc;
    long ac;
    long abc;
    public int nthUglyNumber(int n, int a, int b, int c) {
        ab = lcm(a,b);
        bc = lcm(b,c);
        ac = lcm(a,c);
        abc = lcm(ab,c);
        long low = 0,high = 2_000_000_000L;
        while(low < high)
        {
            long mid = low+((high-low)>>1);
            if(count(mid,a,b,c) >= n)
                high = mid;
            else
                low = mid+1;
        }
        return (int)low;
    }
    public long count(long mid,long a,long b,long c)
    {
        return mid/a+mid/b+mid/c-mid/ab-mid/bc-mid/ac+mid/abc;
    }
    public long lcm(long a,long b)
    {
        return a/gcd(a,b)*b;
    }
    public long gcd(long a,long b)
    {
        while (b != 0) 
        {
            long temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
}