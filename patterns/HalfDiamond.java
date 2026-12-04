/*
Output for n=4
*
* *
* * *
* * * *
* * *
* *
*

 */
import java.util.*;
public class HalfDiamond{
    public static void main(String[] args)
    {
        int n;
        Scanner sc=new Scanner(System.in);
        System.out.println("Your input: ");
        n=sc.nextInt();
        for(int i=1;i<=n;i++)
            {
                for(int j=0;j<i;j++){
                    System.out.print("* ");
                }
                System.out.println();
            }
        for(int i=n-1;i>=1;i--)
            {
                for(int j=0;j<i;j++){
                    System.out.print("* ");
                }
                System.out.println();
            }

        sc.close();
    }
}
