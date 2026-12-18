// 4. Clock Angle Between Hour and Minute Hands
// Scenario
// At Heritage Clockmakers, apprentice Karan checks the accuracy of large lobby analog clocks by calculating the smaller angle in degrees between the hour hand and the minute hand at any given time (such as 3:30).
// Remember the minute hand moves 6 degrees per minute, while the hour hand moves 30 degrees per hour plus 0.5 degrees per minute. Report the smaller angle (0 to 180 degrees).
// Hand Positions: Hour angle = (hour % 12) * 30 + minute * 0.5; minute angle = minute * 6.
// Smaller Angle: Absolute difference between hands, subtracting from 360 if above 180.
// Problem Requirement
// Compute the smaller angle in degrees between the hour and minute hands for a given hour and minute.
// Sample Input
// Time: 3:30
// Sample Output
// Smaller Hand Angle at 3:30 -> 75.0 degrees

public class ClockAngle{
    public static void main(String args[]){
        int hour = 11;
        int minutes = 10;
        // int hour = 3;
        // int minutes = 30;
        double hourAngle = (hour % 12) * 30 + (minutes * 0.5);
        double minuteAngle = (minutes * 6);
        double change = Math.abs(hourAngle - minuteAngle);
        System.out.println("Hour : " + hourAngle);
        System.out.println("Minute : " + minuteAngle);
        if(change > 180){
            System.out.println("Angle : " + (360-change));
        }else{
            System.out.println("Angle : " + change);
        }
    }
}