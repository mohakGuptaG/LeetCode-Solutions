class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        // 1. Mark illumination ranges using a difference array
        for (int i = 0; i < n; i++) {
            int v = lights[i];
            if (v > 0) {
                int left = Math.max(0, i - v);
                int right = Math.min(n - 1, i + v);
                diff[left]++;
                diff[right + 1]--;
            }
        }

        // 2. Build prefix sum to determine which positions are already lit
        boolean[] isLit = new boolean[n];
        int activeLights = 0;
        for (int i = 0; i < n; i++) {
            activeLights += diff[i];
            if (activeLights > 0) {
                isLit[i] = true;
            }
        }

        // 3. Greedy scan to place minimum new bulbs
        int addedBulbs = 0;
        int i = 0;
        while (i < n) {
            if (isLit[i]) {
                i++;
            } else {
                // Place a bulb at i + 1 to cover i, i + 1, and i + 2
                addedBulbs++;
                i += 3;
            }
        }

        return addedBulbs;
    }
}
