import java.util.Scanner;
public class K {
public static void main(String[] args){
    int n,count=0;
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter a number");
    n=sc.nextInt();
    //int sum =0;
    for(int i =1;i<=n;i++){
        if(i%2==0){
        count=count+1;
}

    }
    System.out.println(count);
}
} 
