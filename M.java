import java.util.Scanner;

public class M {
   public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      System.out.println("enter your marks:");
      int m = sc.nextInt();
      if (m>=95) {
         System.out.println("Outstanding");
      } else if (m>=90) {
         System.out.println("Excellent");
      } else if (m>=70) {
         System.out.println(" veryGood");
      } else if (m >= 50) {
         System.out.println("Good");
      } else if (m<50){
         System.out.println("Fail");
      }

   }
}
