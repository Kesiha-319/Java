import java.util.*;
public class ATM {
public static void main(String args[]){
Scanner sc= new Scanner(System.in);
int balance=sc.nextInt();
int withdraw=sc.nextInt();
if(balance<withdraw)
{
    System.out.println("Insufficient balance");
}
else if(balance%100==0)
{
    System.out.println("collect ur cash");
}
}
}


//write a program to simulate a simple atm
 //Input-> account balance and amount to withdraw
 //If requested amount> balance->print" insufficient balance
 //if amount is a multiple of 100  " collect your cash"
 //otherwise print "amount should be in multiple of 100 "