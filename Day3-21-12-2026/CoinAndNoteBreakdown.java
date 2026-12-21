// 13. Exact Change Coin & Note Minimum Breakdown
// Scenario
// At Central Metro Vending, customers insert large notes and expect exact change in the fewest Indian notes/coins from Rs 500, 200, 100, 50, 20, 10, 5, 2, and 1.
// Compute change owed when a passenger pays Rs 2000 for a Rs 637 ticket and display the count of each note and coin handed back.
// Change Owed: Paid amount minus ticket fare.
// Greedy Division: Divide and take remainder sequentially from Rs 500 down to Re 1.
// Problem Requirement
// Calculate exact change from Rs 2000 minus Rs 637 broken into standard Rupee denominations.
// Sample Input
// Paid: Rs 2000 | Ticket Fare: Rs 637
// Sample Output
// Change Owed: Rs 1363 500x2 | 200x1 | 100x1 | 50x1 | 10x1 | 2x1 | 1x1

public class CoinAndNoteBreakdown {
    public static String breakdownMoney(int owedMoney, String owed){
        // check for 500
        owed = "500 x " + owedMoney / 500 + " | ";
        owedMoney %= 500;

        // check for 200
        owed = owed + "200 x "+ owedMoney / 200 + " | ";
        owedMoney %= 200;
        
        // check for 100
        owed = owed + "100 x " + owedMoney / 100 + " | ";
        owedMoney %= 100;
        
        // check for 50
        owed = owed + "50 x " + owedMoney / 50 + " | ";
        owedMoney %= 50;
        
        // check for 10
        owed = owed + "10 x " + owedMoney / 10 + " | ";
        owedMoney %= 10;
        
        // check for 2
        owed = owed + "2 x " + owedMoney / 2 + " | ";
        owedMoney %= 2;
        
        // check for 1
        owed = owed + "1 x " + owedMoney / 1;
        return owed;
    }
    public static void main(String args[]){
        int amount = 2000;
        int ticketFare = 1567;
        String owed = "";
        int owedMoney = amount - ticketFare;
        System.out.println("Change Owed : " + owedMoney);
        System.out.println("BreakDown : " + breakdownMoney(owedMoney, owed));
    }
}
