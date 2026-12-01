import java.util.*;
public class EmirpNo {
    public static void main(String[] args)
    {
        int num, rev=0, c=0,temp;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter");
        num=sc.nextInt();
        temp=num;
        for(int i=2;i<num;i++)
            {
                if(num%i==0){
                    c++;
                    break;
                }
            }
        if(c==0)
            {
                while(temp>0)
                    {
                        int d=temp%10;
                        rev=rev*10+d;
                        temp=temp/10;
                    }
                for(int j=2;j<rev;j++){
                    if(rev%j==0){
                        c++;
                        break;
                    }
                }
            }
        if( c==0 && rev!=num )
            System.out.println(num+" is an emirp number");
        else
            System.out.println(num+" is not an emirp number");
        
        sc.close();

    }
}
