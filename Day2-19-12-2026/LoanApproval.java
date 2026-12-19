// 5. Three-Factor Loan Approval Risk Tier Screener
// Scenario
// At ApexCredit Bank, credit officers review three applicant numbers before quoting interest rates: credit score (0-900), annual income, and monthly debt-to-income percentage. Approval rules: score < 600 is Rejected; score 600-749 with debt <= 35% and income >= Rs 400000 is 'Approved (Standard 11.5%)'; score >= 750 with debt <= 40% is 'Approved (Prime 9.0%)'; all other combinations require 'Manual Review'.
// Screen an applicant with score 780, income Rs 900000, and debt ratio 32%.
// Priority Screening: Reject < 600 first; check Prime >= 750 with debt <= 40%; check Standard 600-749 with debt <= 35% and income >= 400000; else Manual Review.
// Verdict: Print full decision label.
// Problem Requirement
// Classify a loan application into Prime, Standard, Manual Review, or Rejected using three financial measures.
// Sample Input
// Credit Score: 780 | Annual Income: Rs 900000 | Debt Ratio: 32%
// Sample Output
// Loan Decision: Approved (Prime 9.0%)


public class LoanApproval{
    public static String checkLoanDecision(int score, int income, int debt){
        if(score < 600){
            return "Rejected";
        }else if(score >= 750 && debt <= 40){
            return "Approved (Prime 9.0%)";
        }else if(score >= 600 && score <= 749){
            if(debt <= 35 && income >= 400000){
                return "Approved (Standard 11.5%)";
            }
        }
        return "Manual Review";
    }
    public static void main(String args[]){
        int score = 780;
        int income = 900000;
        int debt = 32;

        System.out.println("Loan Decision : "+checkLoanDecision(score, income, debt));
    }
}