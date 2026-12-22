// 15. Parcel Delivery Priority Lane Score Assigner
// Scenario
// Before morning dispatch, supervisor Rakesh computes a simple numeric priority rating: fragile adds +40 points, perishable adds +50 points, express adds +30 points, and distance over 200 km adds +20 points. Ratings >= 80 label 'Tier-1 Urgent', 40-79 label 'Tier-2 Fast', and <40 label 'Tier-3 Standard'.
// Evaluate a fragile, express, 250 km parcel (non-perishable) and print its score and label.
// 1. Additive Points: Fragile (+40), Perishable (+50), Express (+30), Distance > 200 km (+20).
// 2. Tiers: >=80 Urgent, >=40 Fast, <40 Standard.
// Problem Requirement
// Sum conditional priority points for a shipment and assign its urgency tier.
// Sample Input
// Fragile: Yes | Perishable: No | Express: Yes | Distance: 250 km
// Sample Output
// Priority Score: 90 | Tier: Tier-1 Urgent


public class ParcelDeliveryPriorityAssigner {
    public static int calculateScore(boolean fragile, boolean perishable, boolean express, int distance){
        int score = 0;
        if(fragile) score += 40;
        if(perishable) score += 50;
        if(express) score += 30;
        if(distance > 200) score += 20;
        return score;
    }
    public static String checkTier(int score){
        if(score >= 80){
            return "Tier-1 Urgent";
        }else if(score >= 40 && score <= 79){
            return "Tier-2 Fast";
        }else{
            return "Tier-3 Standard";
        }
    }
    public static void main(String args[]){
        boolean fragile = true;
        boolean perishable = false;
        boolean express = true;
        int distance = 250;
        int score = calculateScore(fragile, perishable, express, distance);
        String tier = checkTier(score);
        System.out.println("Priority Score : " + score + " | Tier : " + tier);
    }
}
