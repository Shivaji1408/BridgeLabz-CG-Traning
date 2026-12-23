// 1. Spiral Clockwise 3x3 Warehouse Shelf Walk
// Scenario
// Inside a 3-by-3 square shelf grid ([[1,2,3],[4,5,6],[7,8,9]]), inventory drone Zippy inspects every bin strictly along a clockwise inward spiral—top row left-to-right, right column top-to-bottom, bottom row right-to-left, left column bottom-to-top, then the center cell.
// Track top, bottom, left, and right boundaries narrowing inward until every cell has been visited once.
// 1. Boundary Shrink: Sweep top row (top++), right col (right--), bottom row (bottom--), left col (left++).
// 2. Output: Print all 9 visited bin numbers in spiral order.
// Problem Requirement
// Visit and print every cell of a 3-by-3 grid in clockwise inward spiral order.
// Sample Input
// 3x3 Grid: [[1, 2, 3], [4, 5, 6], [7, 8, 9]]
// Sample Output
// Spiral Order: [1, 2, 3, 6, 9, 8, 7, 4, 5]

public class SpiralClockwisePattern{
    public static void printSpiral(int[][] grid){
        int startRow = 0;
        int startCol = 0;
        int endRow = grid.length -1;
        int endCol = grid[0].length -1;

        System.out.print("Spiral Order : [ ");
        while(startRow <= endRow && startCol <= endCol){
            // First Column to End Column
            for(int j=startCol; j<=endCol; j++){
                System.out.print(grid[startRow][j]+", ");
            }

            // Second Row to Last Row
            for(int i=startRow+1; i<=endRow; i++){
                System.out.print(grid[i][endCol] + ", ");
            }

            // Second Last Column to Second Column
            for(int j=endCol-1; j>=startCol; j--){
                System.out.print(grid[endRow][j] + ", ");
            }

            // Second Last Row to Second Row
            for(int i=endRow-1; i>=startRow+1; i--){
                System.out.print(grid[i][startCol] + ", ");
            }
            startRow++;
            startCol++;
            endRow--;
            endCol--;
        }
        System.out.print("]");
    }
    public static void main(String args[]){
        int[][] grid = {{1,2,3},{4,5,6},{7,8,9}};
        printSpiral(grid);
    }
}