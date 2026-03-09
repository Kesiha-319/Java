public class lengthofthelastword {
    public static int lastword(String s){
String[]arr=s.trim().split(" ");
int length=0;
 for(int i=0;i<arr.length;i++)
    length=arr[i].length();

return length;
    }



    public static void main(String args[]){
        String s="Hello World kesika yashhhh";
        System.out.println(lastword(s));
    }
}
    

