// took help !! not my own solution :`)

class Solution {
    public int findCenter(int[][] edges) {
        // The center node must appear in both the first and second edge
        if (edges[0][0] == edges[1][0] || edges[0][0] == edges[1][1]) {
            return edges[0][0];
        }
        return edges[0][1];
    }
}

