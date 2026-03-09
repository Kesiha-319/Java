import java.util.Arrays;
class frequency{
    public static int frequencyarray(int[]arr){
         Arrays.sort(arr);
         int count=0;
         for(int i=0;i<arr.length;i++){
          if( arr[i]==arr[i+1]){
            count++;
          }
//System.out.println(arr[i]);
         }
         return count;
    }
    
    public static void main(String args[]){
        int[]arr={1,1,2,1,3,1,4};
         System.out.println(frequencyarray(arr));
    }
}
