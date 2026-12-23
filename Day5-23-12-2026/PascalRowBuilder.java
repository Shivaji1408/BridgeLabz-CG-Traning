// 4. Number Triangle Pascal Rows Builder (5 Rows)
// Scenario
// Math teacher Anita draws 5 symmetrical rows of Pascal's counting triangle on the chalkboard: Row 1 is [1], Row 2 is [1, 1], Row 3 is [1, 2, 1], and every inner entry equals the sum of the two entries directly above it.
// Construct all 5 rows neatly and display each row.
// 1. Outer Edges: Every row starts and ends with 1.
// 2. Inner Rule: Entry (r, c) equals (r-1, c-1) plus (r-1, c).
// Problem Requirement
// Generate and print the first 5 rows of Pascal's number triangle.
// Sample Input
// Rows: 5
// Sample Output
// 1
// 1 1
// 1 2 1
// 1 3 3 1
// 1 4 6 4 1

public class PascalRowBuilder {
    public static void main(String args[]){
        int n = 5;
    for (int i = 0; i < n; i++) {
        for (int j = 0; j < n - i - 1; j++) {
            System.out.print(" ");
        }
        int val = 1;
        for (int k = 0; k <= i; k++) {
            System.out.print(val + " ");
            if (k < i) {
                val = val * (i - k) / (k + 1);
            }
        }
        System.out.print("\n");
    }
    }
}
