class Solution {
    public int flipLights(int n, int presses) {
        // Only the first 3 bulbs determine the entire pattern
        n = Math.min(n, 3);
        
        if (presses == 0) {
            return 1;
        }
        if (presses == 1) {
            // n=1 -> 2 states, n=2 -> 3 states, n>=3 -> 4 states
            return new int[]{2, 3, 4}[n - 1];
        }
        if (presses == 2) {
            // n=1 -> 2 states, n=2 -> 4 states, n>=3 -> 7 states
            return new int[]{2, 4, 7}[n - 1];
        }
        
        // For presses >= 3, all 2^n combinations are reachable
        return (int) Math.pow(2, n); // Returns 2, 4, or 8
    }
}
