import java.util.*;
public class LargestNumber{
    public static void main(String[] args){
        System.out.println("enter the number a:");
        Scanner sc=new Scanner(System.in);
        int a =sc.nextInt();
        System.out.println("enter the number b");
        int b = sc.nextInt();
        if(a<b)
        {
            System.out.println("the a is largest");
        }
        else if
        (a>b)
        {
            System.out.println("the b is smaller");
        }
    }
}

