import java.util.Scanner;
public class L {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int a,b,c;
        System.out.println("Enter a value: ");
        a=sc.nextInt();
         System.out.println("Enter b value: ");
         b=sc.nextInt();
          System.out.println("Enter c value: ");
        c=sc.nextInt();
        if(a>b && a>c){
            System.out.println(" a is largest");

        }else if(b>a && b>c){
            System.out.println(" b is largest");
           
        }else if(c>a && c>b){
            System.out.println(" c is largest");
        }else if(a==b && b==c && c==a){
            System.out.println("All are equal");
        }

    }
    
}
 
    

