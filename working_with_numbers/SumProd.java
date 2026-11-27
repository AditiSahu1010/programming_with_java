import java.util.*;
public class SumProd {
    public static void main(String[] args)
    {
        int d;
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter a number greater than 0:");
        int num = sc.nextInt();
        int sum=0,prod=1;

        while(num>0)
        {
            d = num %10;
            sum=sum+d;
            prod=prod*d;
            num = num /10;
        }
        sc.close();
        System.out.println("Sum of digits of a no.:"+sum);
        System.out.println("Products of digits of a no.:"+prod);
    }
    
}
