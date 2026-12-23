// 8. Number Line Longest Consecutive Run Spotter
// Scenario
// Race coordinator Vikram receives mixed finish-badge numbers ([100, 4, 200, 1, 3, 2]) and looks for the length of the longest consecutive whole-number run (here 1, 2, 3, 4 gives length 4).
// Sort or inspect neighbors in place and count consecutive +1 steps (ignoring duplicates) to print the longest run length.
// 1. Ignore Duplicates: Repeated equal values do not break or inflate a streak.
// 2. Output: Print longest consecutive whole-number sequence length.
// Problem Requirement
// Find the longest unbroken consecutive whole-number sequence length inside an unsorted list.
// Sample Input
// Badge Numbers: [100, 4, 200, 1, 3, 2]
// Sample Output
// Longest Consecutive Run Length: 4

import java.util.Arrays;
public class LongestConsecutiveRunSpotter {
    public static int findMaxRunLength(int[] badges){
        if(badges.length == 0){
            return 0;
        }
        int current = 1;
        int max = 1;
        for(int i=1; i<badges.length; i++){
            int check = badges[i] - badges[i-1];
            if(check == 1){
                current++;
            }else if(check > 1){
                current = 1;
            }

            if(max < current){
                max = current;
            }
        }
        return max;
    }
    public static void main(String args[]){
        // int[] badges = {100, 24, 200, 11, 23, 22, 33, 34, 35, 36, 37, 38, 39};
        int[] badges = {100, 4, 200, 1, 3, 2};
        Arrays.sort(badges);
        int maxLength = findMaxRunLength(badges);
        System.out.println("Longest Consecutive Run Length : " + maxLength);
    }
}
