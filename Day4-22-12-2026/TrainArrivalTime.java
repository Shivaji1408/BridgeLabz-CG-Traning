// 14. Train Arrival 24-Hour Time Addition With Day Wrap
// Scenario
// Station announcer Meera adds a train's travel duration (in minutes) onto its departure time (24-hour HH and MM) to announce the exact arrival clock time and note how many days later it arrives.
// Starting at 22:45 with a 195-minute journey, compute exact arrival day offset and HH:MM.
// 1. Convert to Total Minutes: (hour * 60 + minute) + duration.
// 2. Wrap Days: Days ahead = total / 1440; remaining minutes split back into HH and MM.
// Problem Requirement
// Add travel minutes onto a 24-hour departure time and compute arrival time and day rollover.
// Sample Input
// Departure: 22:45 | Travel Duration: 195 minutes
// Sample Output
// Arrival Time: 02:00 (+1 day)

public class TrainArrivalTime {
    public static int[] findTravelTime(int departure[], int duration, int[] arrivalTime){
        int hour = departure[0];
        int minute = departure[1];
        int time = (hour * 60) + minute + duration;
        int daysAhead = time / 1440;
        time = time % 1440;

        int newHour = time / 60;
        int newMinute = time % 60;
        arrivalTime[0] = newHour;
        arrivalTime[1] = newMinute;
        arrivalTime[2] = daysAhead;
        return arrivalTime;
    }

    public static void printArrivalTime(int[] arrivalTime){
        if(arrivalTime[2] > 0){
            System.out.println("Arrival Time : " + String.format("%02d:%02d", arrivalTime[0], arrivalTime[1]) + " (+" + arrivalTime[2] + " day)");    
        }else{
            System.out.println("Arrival Time : " + String.format("%02d:%02d", arrivalTime[0], arrivalTime[1]));
        }
    } 
    public static void main(String args[]){
        int[] departure = {22,45};
        int duration = 195;
        int[] arrivalTime = new int[3];
        findTravelTime(departure, duration, arrivalTime);
        printArrivalTime(arrivalTime);
    }    
}
