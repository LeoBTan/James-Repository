import java.util.Scanner;
public class HelpMePls {
    public static void main(String[]args){
        Scanner scan=new Scanner(System.in);
        System.out.println("What is your family name?");
            String familyName=scan.nextLine();
        System.out.println("What is your first name?");
            String firstName=scan.nextLine();
        System.out.println("What is your hourly pay?");
            double pay=scan.nextDouble();
        System.out.println("How many hours have you worked this week?");
            double hoursWorked=scan.nextDouble();
        System.out.println("What is your tax catagory?(A,B,C,D,E)");
            String taxCategory=scan.nextLine();
            scan.nextLine();
        System.out.println("Would you like a $20 deduction from weekly pay as contribution to the United Way Charity?(Y/N)");
            String donation=scan.nextLine();
            int tax;

            tax = switch (taxCategory) {
            case "A" -> 0;
            case "B" -> 10;
            case "C" -> 20;
            case "D" -> 29;
            case "E" -> 35;
            default -> 0;
        };
int charity;
        if(donation.equals("Y")){
            charity=20;
        }
        else{
            charity=0;
        }
        double amountTaxed=pay*hoursWorked*0.01*tax;
        double netPay=(pay*hoursWorked)-(pay*hoursWorked)*(0.01*tax)-charity;
        double grossPay=pay*hoursWorked;
        double deductions=-charity+grossPay-amountTaxed;
        System.out.println("Full name= " + firstName + " " + familyName);
        System.out.println("Your gross pay is: " + grossPay);
        System.out.println("Your net pay is: " + netPay);
        System.out.println("Your deductions are: " + deductions);
    }

}


