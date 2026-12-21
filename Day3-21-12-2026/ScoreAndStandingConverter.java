// 11. University Ending Score & Honors Standing Converter
// Scenario
// At Meridian Institute, ending standing combines 3 numeric subject marks (out of 100) into a percentage, converts percentage to a 10-point score (percentage / 10.0), and checks honors: >= 8.5 earns 'First Division with Distinction' (only if every single subject mark is >= 50), >= 6.0 earns 'First Division', >= 4.0 earns 'Pass', and below 4.0 (or any subject < 40) earns 'Fail'.
// Evaluate subject marks 92, 88, and 90 and display percentage, 10-point score, and ending standing.
// Subject Floor: Any subject strictly below 40 forces 'Fail' regardless of average.
// Honors Floor: Distinction requires 10-point score >= 8.5 AND every subject >= 50.
// Problem Requirement
// Convert 3 subject marks to percentage, 10-point score, and academic standing obeying subject floors.
// Sample Input
// Marks: 92, 88, 90
// Sample Output
// Percentage: 90.00% | Score: 9.00/10 | Standing: First Division with Distinction

public class ScoreAndStandingConverter {
    public static double getPercentage(double mark1, double mark2, double mark3){
        return (mark1 + mark2 + mark3)/3;      // ans = (marks sum) / 300 || (ans * 100) to get percentage
    } 
    public static double getScore(double percentage){
        return percentage/10;
    }
    public static String getStanding(double mark1, double mark2, double mark3, double score){
        if(mark1 < 40 || mark2 < 40 || mark3 < 40){
            return "Fail";
        }else{
            if(score >= 8.5 && mark1>=50 && mark2>=50 && mark3 >= 50){
                return "First Divison With Distinction";
            }else if(score >= 6.0){
                return "First Division";
            }else if(score >= 4.0){
                return "Pass";
            }else{
                return "Fail";
            }
        }
    }
    public static void main(String args[]){
        double mark1 = 92;
        double mark2 = 88;
        double mark3 = 90;
        double percentage = getPercentage(mark1, mark2, mark3);
        double score = getScore(percentage);
        String standing = getStanding(mark1, mark2, mark3, score);
        System.out.println("Percentage : " + String.format("%.2f",percentage) + "%");
        System.out.println("Score : " + String.format("%.2f",score) + "/10");
        System.out.println("Standing : " + standing);
    }
}
