import java.util.*;
public class TechNumber{
    public static void main(String[] args)
    {
        int num, numDig=0, i, fh,sh;
        Scanner sc=new Scanner(System.in);
        System.out.println("A number with even number of digits:");
        num=sc.nextInt();
        int temp=num;
        while(temp>0)
            {
                numDig++;
                temp=temp/10;
            }
        if(numDig%2!=0)
            {
                System.out.println("Not a valid input.");
                // return;
                System.exit(0);
            }
        i=(int)Math.pow(10,numDig/2);
        fh=num/i;
        sh=num%i;
        if(Math.pow((fh+sh),2)==num)
            System.out.println("You entered a tech number");
        else
            System.out.println("You didn't enter a tech number");
        sc.close();
    }
}
