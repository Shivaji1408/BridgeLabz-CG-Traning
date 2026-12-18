// 2. Freight Cargo Multi-Zone Distance and Hazard Tariff
// Scenario
// At Continental Haulage, dispatchers price shipments using destination zone ('N' = North Rs 12/kg, 'S' = South Rs 15/kg, 'E' = East Rs 18/kg, 'W' = West Rs 14/kg). Shipments weighing over 50 kg carry a 10% heavy-load handling fee, and hazardous cargo adds a flat Rs 500.00 safety escort surcharge. Finally, priority overnight service multiplies the combined charge by 1.25.
// Calculate the full tariff for a 60 kg hazardous priority shipment heading to Zone 'E'.
// Zone Base: Multiply weight by zone rate (N:12, S:15, E:18, W:14).
// Surcharges: Add 10% of base if weight > 50 kg, then add Rs 500.00 if hazardous.
// Priority Multiplier: Multiply combined total by 1.25 when overnight priority is selected.
// Problem Requirement
// Compute total freight charge combining zone rate, heavy-load fee, hazard escort fee, and priority multiplier.
// Sample Input
// Zone: 'E' | Weight: 60 kg | Hazardous: Yes | Priority: Yes
// Sample Output
// Zone Base Charge  : Rs 1080.00 Heavy Fee (10%)   : Rs 108.00 Hazard Escort Fee : Rs 500.00 Priority Total    : Rs 2110.00


public class CargoMultiZoneCharges{
    public static double calculateFee(double weight, char direction){
        if(direction == 'N'){
            return weight * 12;    // charge -12/kg
        }else if(direction == 'S'){
            return weight * 15;
        }else if(direction == 'E'){
            return weight * 18;
        }else if(direction == 'W'){
            return weight * 14;
        }
        return 0;
    }
    public static double heavyFee(double weight, double fee){
        if(weight > 50){
            return fee*0.10;
        }else{
            return 0;
        }
    }

    public static double priorityCharge(double totalCharge,boolean priority){
        if(priority){
            return totalCharge * 1.25;
        }
        return totalCharge;
    }
    public static void printCharges(double weight, double fee, double heavyFee, boolean hazardous, double totalCharge, boolean priority){
        System.out.println("Zone Based Charge : " + fee);
        System.out.println("Heavy Fee (10%): " + heavyFee);
        if(hazardous){
            totalCharge += 500;
            System.out.println("Hazardous Escort Fee : " + 500);
        }
        System.out.println("Total Charges : " + totalCharge);
        if(priority){
            System.out.println("Priority Total : " + priorityCharge(totalCharge, priority));
        }
    }
    public static void main(String args[]){
        double weight = 60;
        char direction = 'E';
        boolean hazardous = true;
        boolean priority = true;
        double fee = calculateFee(weight, direction);
        double heavyFee = heavyFee(weight, fee);
        double totalCharge = fee + heavyFee;
        printCharges(weight, fee, heavyFee, hazardous, totalCharge, priority);
    }
}