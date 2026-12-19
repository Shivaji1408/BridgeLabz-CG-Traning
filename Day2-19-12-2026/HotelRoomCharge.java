// 7. Hotel Room Tariff With Season, Weekend & Breakfast Rules
// Scenario
// At LakeView Resort, room types charge nightly base rates: 'S' Standard Rs 2500, 'D' Deluxe Rs 4000, and 'U' Suite Rs 7000. Peak-season bookings add 25% onto base, weekend nights add Rs 500 per night, and optional breakfast adds Rs 350 per night.
// Estimate the 3-night total bill for a Peak-season Weekend Deluxe room with breakfast.
// Base & Season: Apply 25% peak uplift directly onto the base nightly rate.
// Per-Night Extras: Add Rs 500 weekend fee and Rs 350 breakfast fee per night, then multiply by total nights.
// Problem Requirement
// Compute total multi-night hotel charges combining room tier, season uplift, weekend fee, and breakfast add-on.
// Sample Input
// Room: 'D' | Nights: 3 | Peak Season: Yes | Weekend: Yes | Breakfast: Yes
// Sample Output
// Nightly Rate : Rs 5850.00 3-Night Total: Rs 17550.00


public class HotelRoomCharge{
    public static double calculateCharges(char room, int nights, boolean peakSeason, boolean weekend, boolean breakfast){
        int charges = 0;
        if(room == 'S'){
            charges = 2500;
        }else if(room == 'D'){
            charges = 4000;
        }else if(room == 'U'){
            charges = 7000;
        }else{
            charges = -1;
        }

        double totalCharge = charges * nights;

        if(peakSeason){
            totalCharge += totalCharge * 0.25;
        }
        if(weekend){
            totalCharge += 500 * nights;
        }
        if(breakfast){
            totalCharge += 350 * nights;
        }
        return totalCharge;
    }
    public static void main(String args[]){
        char room = 'D';
        int nights = 3;
        boolean peakSeason = true;
        boolean weekend = true;
        boolean breakfast = true;

        double totalCharges = calculateCharges(room, nights, peakSeason, weekend, breakfast);
        System.out.println("Nightly Rate : " + totalCharges/3);
        System.out.println(nights + "-Night Rate : " + totalCharges);
    }
}