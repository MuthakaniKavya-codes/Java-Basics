import java.util.Scanner;
public class Programm3 {

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter your marks:");
        int marks = sc.nextInt();
        if(marks >90){System.out.println("Grade is 'A'");

        }else if(marks>75){System.out.println("Grade is 'B'");

            
        }else if(marks>50){
            System.out.println("Grade is 'C'");

        }else if(marks>35){
            System.out.println("Grade is 'D'");

        }else{
            System.out.println("Fail");

        }


    }
    
}
