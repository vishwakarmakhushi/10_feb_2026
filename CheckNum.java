import java.util.Scanner;
public class CheckNum {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter your  num: ");
        int num=sc.nextInt();
        if(num>0){
            System.out.println("number is a positive number");
    }
else{
    System.out.println("number is a negitive number");
}
    }
}