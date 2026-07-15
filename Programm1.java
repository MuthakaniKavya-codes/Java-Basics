import java.util.Scanner;

public class Programm1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a,b;

        System.out.println("Enter a value:");
        a=sc.nextInt();
        System.out.println("Enter b value:");
        b=sc.nextInt();
        if(a>b){
            System.out.println(a+b);
        }else{
            System.out.println(a-b);
        }
    }
    
}
