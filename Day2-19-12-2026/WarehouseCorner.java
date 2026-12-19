// 8. Warehouse Four-Corner Overlap Rectangle Checker
// Scenario
// At MegaBay Storage, floor planner Sanjay verifies whether two reserved rectangular floor zones overlap on the ground map. Zone 1 spans bottom-left (0,0) to top-right (5,5), while Zone 2 spans (3,3) to (8,8). Two rectangles fail to overlap only when one sits completely left, right, above, or below the other.
// Check both zones and also report the overlapping area in square meters if they collide.
// Overlap Area: Compute overlap width = min(x2, x4) - max(x1, x3) and height = min(y2, y4) - max(y1, y3).
// Verdict: Overlap exists when width > 0 AND height > 0.
// Problem Requirement
// Detect whether two axis-aligned rectangles overlap and compute the overlap area.
// Sample Input
// Zone 1: (0,0) to (5,5) | Zone 2: (3,3) to (8,8)
// Sample Output
// Zones Overlap: Yes | Overlap Area: 4 sq.m

public class WarehouseCorner{

    public static int calculateArea(int[][] zone1, int[][] zone2){
        int x1 = zone1[0][0];
        int y1 = zone1[0][1];

        int x2 = zone1[1][0];
        int y2 = zone1[1][1];
    
        int x3 = zone2[0][0];
        int y3 = zone2[0][1];
    
        int x4 = zone2[1][0];
        int y4 = zone2[1][1];

        int width = (Math.min(x2,x4) - Math.max(x1,x3));
        int height = (Math.min(y2,y4) - Math.max(y1,y3));
        int area = width * height;

        return area;
    }

    public static void main(String args[]){
        int[][] zone1 = {{0,0},{5,5}};
        int[][] zone2 = {{3,3},{8,8}};

        int area = calculateArea(zone1, zone2);
        if(area > 0){
            System.out.println("Zone Overlap : Yes");
            System.out.println("Zone Overlap Area : " + area + " sq.m");
        }else{
            System.out.println("Zones Not Overlap");
        }
    }
    

}