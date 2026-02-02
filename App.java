import java.util.Scanner;
public class App {
public static void main (String[]args) {
    Scanner scan=new Scanner(System.in);
    int year =scan.nextInt();
    int month=scan.nextInt();
    int day=scan.nextInt();
    String a=null;

switch(month){
    case 1:
        a = "January";
        break;
    case 2:
        a = "February";
        break;
    case 3:
        a = "March";
        break;
    case 4:
        a = "April";
        break;
    case 5:
        a = "May";
        break;
    case 6:
        a = "June";
        break;
    case 7:
        a = "July";
        break;
    case 8:
        a = "August";
        break;
    case 9:
        a = "September";
        break;
    case 10:
        a = "October";
        break;
    case 11:
        a = "November";
        break;
    case 12:
        a = "December";
        break;
    default:
        a = "";

}
System.out.println(a + " " + day + ", " + year);
}
}