import java.util.*;
public class marks {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int mark1=sc.nextInt();
        int mark2=sc.nextInt();
        int mark3=sc.nextInt();
        if(mark1>=40 && mark2>=40 && mark3>=40)
        {
            System.out.println("pass");
        }
        else if(mark1>=35&&mark1<=39 && mark2>=40 && mark2>=40|| mark2<=35&&mark2>=39 && mark3>=40&&mark3>=40|| mark3<=35&&mark3>=39 && mark1>=40&&mark1>=40)
        {
            System.out.println("grace marks");
        }else{
            System.out.println("fail");
        }
}
}  

