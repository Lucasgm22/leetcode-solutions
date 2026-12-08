/*
 * 542. 01 Matrix
 * Difficulty: Medium
 * https://leetcode.com/problems/01-matrix/
 *
 * ──────────────────────────────────────────────────
 *
 * Given an m x n binary matrix mat, return the distance of the nearest
 * 0 for each cell.
 *
 * The distance between two cells sharing a common edge is 1.
 *
 *
 *
 * Example 1:
 *
 * Input: mat = [[0,0,0],[0,1,0],[0,0,0]]
 * Output: [[0,0,0],[0,1,0],[0,0,0]]
 *
 * Example 2:
 *
 * Input: mat = [[0,0,0],[0,1,0],[1,1,1]]
 * Output: [[0,0,0],[0,1,0],[1,2,1]]
 *
 *
 *
 * Constraints:
 *
 * 	• m == mat.length
 *
 * 	• n == mat[i].length
 *
 * 	• 1 <= m, n <= 10^4
 *
 * 	• 1 <= m * n <= 10^4
 *
 * 	• mat[i][j] is either 0 or 1.
 *
 * 	• There is at least one 0 in mat.
 *
 *
 *
 * Note: This question is the same as 1765:
 * https://leetcode.com/problems/map-of-highest-peak/
*/

//O(m*n) in time;
//O(m*n) in space;
class Solution {
    private static int[][] DIRECTIONS = new int[][] {{-1, 0}, {0, 1}, {1, 0}, {0, -1}};

    public int[][] updateMatrix(int[][] mat) {
        int m = mat.length;
        int n = mat[0].length;
        int[][] ans = new int[m][n];
        Queue<int[]> bfsQueue = new LinkedList<>();

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (mat[i][j] == 0) {
                    ans[i][j] = 0; //mark as visited and add to the queue
                    bfsQueue.offer(new int[] {i, j});
                } else {
                    ans[i][j] = -1; //-1 means not visited, n means visited in the n-th level
                }
            }
        }

        bfs(mat, bfsQueue, ans);

        return ans;
    }

    private boolean isInBounds(int[][] mat, int i, int j) {
        return -1 < i && i < mat.length
            && -1 < j && j < mat[0].length;
    }

    private void bfs(int[][] mat, Queue<int[]> queue, int[][] visited) {
        int nextLevel = 1;

        while (!queue.isEmpty()) {
            int sizeCurLevel = queue.size();
            for (int i = 0; i < sizeCurLevel; i++) {
                int[] curPos = queue.poll();
                for (int[] dir: DIRECTIONS) {
                    int adjI = curPos[0] + dir[0];
                    int adjJ = curPos[1] + dir[1];
                    if (isInBounds(mat, adjI, adjJ) && visited[adjI][adjJ] == -1) { //if not visited
                        visited[adjI][adjJ] = nextLevel; //mark as visited
                        queue.offer(new int[] {adjI, adjJ}); //add to queue
                    }
                }
            }

            nextLevel++;
        }
    }
}
