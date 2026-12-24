// 9. Hollow Symmetrical Diamond Star Frame Printer
// Scenario
// Craft fair designer Maya stencils a neat 7-row symmetrical hollow diamond using '*' edges and blank inner spaces—widening from Row 1 to Row 4, then mirroring cleanly back down to Row 7.
// Print the full upper and lower halves using nested spacing and border rules.
// Symmetry: Half-height 4 builds 7 rows total (rows 1..4 up, 3..1 down).
// Hollow Edges: Only outer star borders print '*' while inner cells stay spaces.
// Problem Requirement
// Print a 7-row hollow symmetrical star diamond using nested repetitions.
// Sample Input
// Half Height: 4 (Total 7 rows)

public class HollowSymmetricalDiamond {
    public static void main(String[] args) {
        int n = 4;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= 2 * i - 1; j++) {
                if (j == 1 || j == 2 * i - 1) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }

        for (int i = n - 1; i >= 1; i--) {
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= 2 * i - 1; j++) {
                if (j == 1 || j == 2 * i - 1) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}