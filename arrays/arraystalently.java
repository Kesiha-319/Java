import java.util.*;
import java.util.Arrays;
class arraystalently{
    public static void main(String args[]){
Scanner sc=new Scanner(System.in);
int[]arr=new int[7];
for(int i=0;i<arr.length;i++){
    arr[i]=sc.nextInt();
}
    Arrays.sort(arr);
for(int i=0;i<arr.length;i++){
if(arr[i]%2==0){
    System.out.print(arr[i] + " ");
}
}
for(int i=0;i<arr.length;i++){
    if(arr[i]%2==1){
        System.out.println(arr[i]+ " ");
    }
}

    }
}