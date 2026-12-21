// 12. Water Supply Meter Tiered Commercial Bill
// Scenario
// CityWater bills shops in kiloliters: 0-20 kL @ Rs 15, 21-50 kL @ Rs 28, above 50 kL @ Rs 42. Shops using under 15 kL earn a Rs 100 conservation rebate; shops exceeding 60 kL pay a 12% water-stress levy on the usage charge.
// Calculate the bill for a restaurant consuming 65 kL for the current month.
// Progressive Slabs: First 20 @ Rs 15, next 30 @ Rs 28, remainder @ Rs 42.
// Rebate / Levy: Under 15 kL deducts Rs 100; above 60 kL adds 12% levy on usage charge.
// Problem Requirement
// Compute a commercial water bill across three progressive slabs plus rebate or high-usage levy.
// Sample Input
// Usage: 65 kL
// Sample Output
// Usage Charge: Rs 1770.00 | Levy (12%): Rs 212.40 | Total: Rs 1982.40

public class WaterSupplyBill {
    public static double getCharge(int usage){
        double charge = 0;
        if(usage >= 0 && usage <= 20){
                charge = usage * 15;
        }else if(usage >= 21 && usage <= 50){
            charge = usage * 28;
        }else{
            charge = usage * 42;
        }

        if(usage < 15){
            charge -= 100;
        }

        return charge;
    }

    public static double getLevyCharges(int usage, double charge){
        if(usage > 60){
            return charge * 0.12;
        }
        return 0;
    }
    public static void main(String args[]){
        int usage = 60;
        double charge = getCharge(usage);
        double levy = getLevyCharges(usage,charge);
        System.out.println("Usage Charge : " + String.format("%.2f",charge));
        System.out.println("Levy (12%): " + String.format("%.2f", levy));
        System.out.println("Total Charge : " + String.format("%.2f",(charge + levy)));
    }
}
