public class leetcode1 {
    public static String reverse(String s){
String[]arr=s.trim().split(s);
String result=" ";
for(int i=arr.length;i>0;i--){
      result+=arr[i];
      if(i!=0){
   result+=" ";
      }

}

return result;
    }
    

    public static void main(String args[]){
        String s="the sky is blue";
        System.out.println(reverse(s));
    }
    
}
