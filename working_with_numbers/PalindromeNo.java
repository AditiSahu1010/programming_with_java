import java.util.*;
public class PalindromeNo {
    public static void main(String[] args)
    {
        int num,i, rev=0, d;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number:");
        num = sc.nextInt();
        i=num;

        while(num>0){
            d = num%10;
            rev = rev*10 +d;
            num=num/10;
        }
        System.out.println("The reversed no. is:"+rev);
            if(i==rev)
        System.out.println("Entered no. is a palindrome number.");
        else
            System.out.println("Entered no. is not a palindrome number.");
        sc.close();
    }
}
