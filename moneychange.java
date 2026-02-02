import java.util.Scanner;
public class moneychange {
    public static void main(String[]args){
        Scanner scan=new Scanner(System.in);
        System.out.println("What is your income?");
        double income=scan.nextDouble();
        System.out.println("What is your housing cost?");
        double houseCost=scan.nextDouble();
        System.out.println("How many children do you have?");
        int totalChildren=scan.nextInt();
        System.out.println("How many children do you have attending school?");
        int schoolChildren=scan.nextInt();

        double tax=income*0.18;

            if(houseCost<=8000){
            if(income<=10000){
                tax=0-totalChildren*500-schoolChildren*500;
            }
            else{
                tax=(income-10000)*0.18-totalChildren*500-schoolChildren*500;
            }
        }
        else{
            tax=income*0.18-totalChildren*500-schoolChildren*500;
        }
        if(tax>2000){
            tax=tax+tax*0.15;
        }
        if(houseCost<6000 && totalChildren>2 && schoolChildren>=1 && tax<0){
            System.out.println("Refund due = "+-tax);
        }
        else if(tax<0){
        System.out.println("You have no tax");
        }
        else{
            System.out.println("Your tax is: "+tax);
        }
        
    }
}
//this is incompleted and does not work cause im stupid
