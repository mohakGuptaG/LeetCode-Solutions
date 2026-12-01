
class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {

        long low = 1;
        long high = 2000000000L;

        long result = 0;

        long lcmAB = lcm(a, b);
        long lcmBC = lcm(b, c);
        long lcmAC = lcm(a, c);

        long lcmABC = lcm(lcmAB, c);

        while (low <= high) {

            long mid = low + (high - low) / 2;

            long count = uglyCount(mid, a, b, c,
                                   lcmAB, lcmBC, lcmAC, lcmABC);

            if (count >= n) {
                result = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        return (int) result;
    }

    public long uglyCount(long p, int a, int b, int c,
                          long lcmAB, long lcmBC,
                          long lcmAC, long lcmABC) {

        return p / a + p / b + p / c
             - p / lcmAB
             - p / lcmBC
             - p / lcmAC
             + p / lcmABC;
    }

    public long gcd(long a, long b) {
        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    public long lcm(long a, long b) {
        return (a / gcd(a, b)) * b;
    }
}
