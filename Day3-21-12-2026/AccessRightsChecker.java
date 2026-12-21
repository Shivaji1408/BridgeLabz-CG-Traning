// 10. Combined Access Rights Checker (View, Edit, Delete)
// Scenario
// At ArchiveVault, compact numeric permission masks encode three rights inside one single number: 1 = View, 2 = Edit, and 4 = Delete. For example, permission code 5 combines View (1) and Delete (4).
// Test permission code 5 against each right independently using paired number-flag checks and print Yes/No beside each right.
// Flag Weights: View = 1, Edit = 2, Delete = 4.
// Separate Checks: Report Yes or No for View, Edit, and Delete independently.
// Problem Requirement
// Decode numeric permission flags (1=View, 2=Edit, 4=Delete) using paired number-flag checks.
// Sample Input
// Permission Code: 5
// Sample Output
// Code 5 -> View: Yes | Edit: No | Delete: Yes

public class AccessRightsChecker {
    public static String checkPermission(int code){
        if(code == 1){
            return "View : Yes | Edit : No | Delete : No";
        }else if(code == 2){
            return "View : No | Edit : Yes | Delete : No";
        }else if(code == 4){
            return "View : No | Edit : No | Delete : Yes";
        }else if(code == 5){
            return "View : Yes | Edit : No | Delete : Yes";
        }else if(code == 6){
            return "View : No | Edit : Yes | Delete : Yes";
        }else if(code == 7){
            return "View : Yes | Edit : Yes | Delete : Yes";
        }else{
            return "Invalid Code";
        }
    }
    public static void main(String args[]){
        int code = 5;
        System.out.println("Code - " + code + " -> " + checkPermission(code));
    }
}
