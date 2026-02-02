import java.util.Scanner;
public class Study {
    public static void main(String[]args){
        Scanner scan= new Scanner(System.in);
        boolean lefside=false;
        int page=scan.nextInt();
        if(page %2==0){
            lefside=true;
        }
        else{
            lefside=false;
        }
    }
}