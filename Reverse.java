import java.util.Scanner;
public class Reverse{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        int original=num;
        int reverse=0;
        while(num>0){
            int k=num%10;
            reverse=reverse*10+k;
            num=num/10;
        }
        if(Original==reverse){
        System.out.println("the original number: "+original);
        }
System.out.println("reverse of the number is: "+reverse);


        
    
    }
}