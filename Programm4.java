  
import java.util.Scanner;
public class Programm4 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a number:");
        int n=sc.nextInt();
        if(n>0){
            if(n%2==0){
                System.out.println("Positive even");
            }else{
                System.out.println("Positive odd");
            }
        }else{
            if(n%2==0){
                System.out.println("Negative even");
            }else{
                System.out.println("Negative odd");
            }
        }
    }
}


