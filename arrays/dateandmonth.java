import java.util.*;
public class dateandmonth {
    public static void main(String args[])
    {
Scanner sc=new Scanner(System.in);
boolean valid=false;
int date=sc.nextInt();
int month=sc.nextInt();
if(month>=1&&month<=12)
if(month==2)
{
valid=(date>=1&&date<=28);
}
else if(month==4||month==6||month==9||month==11)
{
valid=(date>=1&&date<=30);
 }
 else{
    valid=(date>=1 && date<=31);
 }
if(valid){
    System.out.println("valid");
}else
{
    System.out.println("invalid");
}
}
}

 