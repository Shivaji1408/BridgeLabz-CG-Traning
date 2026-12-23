// 3. Terrain Map Saddle-Point Lookout Spotter
// Scenario
// Hiker Arjun searches a 3-by-3 elevation grid ([[3,7,8],[9,11,13],[15,16,17]]) for a special saddle lookout—a point that is strictly the lowest elevation in its own row AND simultaneously the highest elevation in its own column.
// Check each row's minimum value and verify whether that exact cell is also the maximum in its column.
// 1. Dual Condition: Cell must be minimum in its row and maximum in its column.
// 2. Output: Print the value and 1-based row/column position.
// Problem Requirement
// Find the saddle point (row minimum and column maximum) inside a 3-by-3 elevation grid.
// Sample Input
// Grid: [[3, 7, 8], [9, 11, 13], [15, 16, 17]]
// Sample Output
// Saddle Point: 15 at (Row 3, Col 1)


import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class SaddlePointSpotter {
    public static List<Integer> findStrictSaddlePoint(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        
        // Store the unique minimum value for each row (null if not strictly unique)
        Integer[] strictRowMin = new Integer[m];
        for (int i = 0; i < m; i++) {
            int minVal = Integer.MAX_VALUE;
            int count = 0;
            for (int j = 0; j < n; j++) {
                if (grid[i][j] < minVal) {
                    minVal = grid[i][j];
                    count = 1;
                } else if (grid[i][j] == minVal) {
                    count++;
                }
            }
            if (count == 1) {
                strictRowMin[i] = minVal;
            }
        }

        // Check each column's strict maximum against the row's strict minimum
        for (int j = 0; j < n; j++) {
            int maxVal = Integer.MIN_VALUE;
            int maxRow = -1;
            int count = 0;
            for (int i = 0; i < m; i++) {
                if (grid[i][j] > maxVal) {
                    maxVal = grid[i][j];
                    maxRow = i;
                    count = 1;
                } else if (grid[i][j] == maxVal) {
                    count++;
                }
            }
            if (count == 1 && strictRowMin[maxRow] != null && strictRowMin[maxRow] == maxVal) {
                return Arrays.asList(maxRow, j); // Returns [row, col]
            }
        }
        
        return Collections.emptyList(); // No such point exists
    }
    public static void main(String args[]){
        int[][] grid = {{3,4,5},{9,10,11},{15,16,17}};
        List<Integer> lst = findStrictSaddlePoint(grid);
        System.out.println("Saddle Point: "+grid[lst.get(0)][lst.get(1)] + " at (Row " + (lst.get(0)+1) + ", Col " + (lst.get(1)+1)+")");
    }
}
