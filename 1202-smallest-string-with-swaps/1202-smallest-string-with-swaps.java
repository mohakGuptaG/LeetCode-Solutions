// didn't studied graphs and wasn't able to understand the approach

class Solution {
    // Array to keep track of each index's "group leader" (parent)
    int[] parent;

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        parent = new int[n];

        // Step 1: Initially, every index is its own group leader
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        // Step 2: Merge connected indices into the same group
        for (List<Integer> pair : pairs) {
            union(pair.get(0), pair.get(1));
        }

        // Step 3: Group all indices and characters by their group leader
        // Key = group leader, Value = list of indices in that group
        Map<Integer, List<Integer>> groups = new HashMap<>();
        for (int i = 0; i < n; i++) {
            int leader = find(i);
            groups.computeIfAbsent(leader, k -> new ArrayList<>()).add(i);
        }

        char[] result = new char[n];

        // Step 4: For each group, sort the characters and put them back in order
        for (List<Integer> indices : groups.values()) {
            // Collect all characters belonging to this group
            List<Character> chars = new ArrayList<>();
            for (int index : indices) {
                chars.add(s.charAt(index));
            }

            // Sort characters alphabetically (indices are already sorted from Step 3)
            Collections.sort(chars);

            // Place sorted characters back into the sorted positions
            for (int i = 0; i < indices.size(); i++) {
                result[indices.get(i)] = chars.get(i);
            }
        }

        return new String(result);
    }

    // Finds the ultimate group leader of index x
    private int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]); // Path compression (shortcut for speed)
        }
        return parent[x];
    }

    // Connects the groups of x and y together
    private void union(int x, int y) {
        int leaderX = find(x);
        int leaderY = find(y);
        if (leaderX != leaderY) {
            parent[leaderX] = leaderY; // Merge the two groups
        }
    }
}
