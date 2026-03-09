import java.util.*;
public class largestodf3{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("a=");
        int a=sc.nextInt();
        System.out.println("b=");
        int b=sc.nextInt();
        System.out.println("c=");
        int c=sc.nextInt();
        if((a>b)&&(b>c))
        {
            System.out.println("the largest number is a");
        }
        else if(c>a)
        {
            System.out.println("the largest number is b");
        }else
        {
            System.out.println("the largest number is c");
        }
    }
}
