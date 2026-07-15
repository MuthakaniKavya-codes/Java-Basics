
import java.util.Scanner;
public class Programm2 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int age;
        System.out.println("enter your age:");
        age=sc.nextInt();
        if(age>=18){
            System.out.println("your are eligible for vote");
        }else{System.out.println("your are not eligible for vote");

        }

    }
}
