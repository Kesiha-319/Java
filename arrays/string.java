
public class string {
  public static void main(String args[]){
String str="apple";
int[]arr=new int[26];
for(int i=0;i<str.length();i++){
    arr[str.charAt(i)-97]++;
}
for(int i=0;i<arr.length;i++){
    if(arr[i]!=0){
        System.out.println((char)(i+97)+"="+(arr[i]));
        
    }
}
  }
}
