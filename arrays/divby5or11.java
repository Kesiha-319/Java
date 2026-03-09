import java.util.*;
public class divby5or11 {
    public static void main(String args[]){
  Scanner sc=new Scanner(System.in);
  int n=sc.nextInt();
  if((n%5==0)&&(n%11==0))
  {
    System.out.println("the number is divisible by boht");
  }
else if(n%5==0)
  {
    System.out.println("only divisible by 5");
  }
else
    {
        System.out.println("only divisible by11");
    }
  }}

