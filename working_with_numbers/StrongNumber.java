import java.util.*;
public class StrongNumber
{
   static int factorial(int digit)
   {
    int fact=1;
    for(int i=digit;i>0;i--){
        fact= fact*i;
    }
    return fact;
   }

   public static void main(String[] args){

    int num,sum=0,temp;
    Scanner sc=new Scanner(System.in);
    System.out.println("enter number to be checked:");
    num = sc.nextInt();

    if(num<=0){
        System.out.printf("%d is not a strong number.",num);
        sc.close();
        return;
    }
    temp=num;
    while(temp>0)
        {
            int d=temp%10;
            sum+=factorial(d);
            temp/=10;
        }
    if(num==sum){
        System.out.printf("%d is a strong number.",num);
    }
    else
        System.out.printf("%d is not a strong number.",num);
     sc.close();
   }
}
