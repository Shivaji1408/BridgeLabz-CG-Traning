// 2. Grid 90-Degree Clockwise Floor Plan Rotator
// Scenario
// Architect Diya rotates a 3-by-3 floor-plan grid ([[1,2,3],[4,5,6],[7,8,9]]) exactly 90 degrees clockwise so the top entrance faces right instead.
// Swap row and column positions, then reverse every row left-to-right to achieve the crisp 90-degree clockwise rotation in place.
// 1. Two-Step Rotation: First flip across main diagonal, then reverse each row left to right.
// 2. Print: Display all 3 rotated rows.
// Problem Requirement``
// Rotate a 3-by-3 square grid 90 degrees clockwise in place and print the rotated rows.
// Sample Input
// Original: [[1, 2, 3], [4, 5, 6], [7, 8, 9]]
// Sample Output
// Rotated 90 Clockwise:
// [7, 4, 1]
// [8, 5, 2]
// [9, 6, 3]

import java.util.Arrays;

public class ClockwiseFloorRotator {
    public static void clockwiseShiftedMatrix(int[][] grid){
        int n = grid.length;

        // 1. Transpose the grid
        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {
                int temp = grid[i][j];
                grid[i][j] = grid[j][i];
                grid[j][i] = temp;
            }
        }

        // 2. Reverse each row
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n / 2; j++) {
                int temp = grid[i][j];
                grid[i][j] = grid[i][n - 1 - j];
                grid[i][n - 1 - j] = temp;
            }
        }
    }
    public static void main(String args[]){
        int[][] grid = {{1,2,3},{4,5,6},{7,8,9}};
        clockwiseShiftedMatrix(grid);
        for (int[] row : grid) {
            System.out.println(Arrays.toString(row));
        }
    }
}
