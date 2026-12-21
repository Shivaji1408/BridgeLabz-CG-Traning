// 9. Smart Thermostat Seasonal Energy Mode Selector
// Scenario
// At GreenTower Offices, the facility panel selects an air-conditioning mode from season ('S' Summer, 'W' Winter) and current room temperature in Celsius. In Summer: >28 C triggers 'High Cool', 23-28 C triggers 'Eco Cool', <23 C triggers 'Fan Only'. In Winter: <16 C triggers 'High Heat', 16-22 C triggers 'Eco Heat', >22 C triggers 'Fan Only'.
// Determine the active mode for Summer at 26 C and display recommended target temperature.
// Season Choice: Branch cleanly on 'S' vs 'W'.
// Temp Thresholds: Apply matching cooling/heating bands and display active mode.
// Problem Requirement
// Select the thermostat operating mode from season letter and indoor temperature.
// Sample Input
// Season: 'S' (Summer) | Room Temp: 26 C
// Sample Output
// Season: Summer | Temp: 26 C -> Mode: Eco Cool

public class ThermostatModeSelector {
    public static String checkMode(char season, int temperature){
        if(season == 'S'){
            if(temperature > 28){
                return "High Cool";
            }else if(temperature >= 23 && temperature <= 28){
                return "Eco Cool";
            }else{
                return "Fan Only";
            }
        }else{
            if(temperature < 16){
                return "High Heat";
            }else if(temperature >= 16 && temperature <= 22){
                return "Eco Heat";
            }else{
                return "Fan Only";
            }
        }
    }
    public static void main(String args[]){
        char season = 'S';
        int temperature = 26;
        if(season == 'S'){
            System.out.println("Season : Summer");
        }else{
            System.out.println("Season : Winter");
        }
        System.out.println("Temperature : " + temperature + " C");
        System.out.println("Mode : " + checkMode(season, temperature));
    }
}
