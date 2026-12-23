// 5. Daily Profit Best Unbroken Streak Total
// Scenario
// Shop owner Harish records daily net profit/loss across 8 bumpy days: [-2, 1, -3, 4, -1, 2, 1, -5] hundreds. He wants to know the highest combined total earned across any single unbroken run of consecutive days.
// Track current streak sum resetting to current day whenever adding yesterday makes things worse, keeping the all-time best streak seen.
// 1. Extend or Restart: Choose max(current day alone, running streak + current day).
// 2. Peak Total: Save and print the maximum unbroken streak total.
// Problem Requirement
// Find the largest sum earned across any contiguous stretch of daily profit/loss entries.
// Sample Input
// Daily Profit/Loss: [-2, 1, -3, 4, -1, 2, 1, -5]
// Sample Output
// Best Unbroken Streak Total: 6

public class DailyProfitBestUnbrokenStreak {
    public static int checkStreak(int[] days){
        int currentStreak = 0;
        int maxStreak = 0;

        for(int i=0; i<days.length; i++){
            currentStreak += days[i];
            if(currentStreak < 0){
                currentStreak = 0;
            }

            if(maxStreak < currentStreak){
                maxStreak = currentStreak;
            }
        }
        
        
        return maxStreak;
    }
    public static void main(String args[]){
        int[] days = {-2, 1, -3, 4, -1, 2, 1, -5};
        int streak = checkStreak(days);
        System.out.println("Best Unbroken Streak Total : " + streak);
    }
}
