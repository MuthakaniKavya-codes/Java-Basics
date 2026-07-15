import java.util.Scanner;
public class N {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number");
        int n=sc.nextInt();
        int rev=1,i=1;
        while(n>=0){
           int rem=n%10;
           rev=rev*10+rem;
        
        }
        System.out.println("reverse of the given number is "+ rev);

    }
    
}
