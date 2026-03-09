public class leetcode {
    public static void main(String[] args){
        int n=15;
        int count=0 ;

        String binary=Integer.toBinaryString(n);
        char[]arr=binary.toCharArray();
        for(int i=0;i<arr.length;i++){
            if(arr[i]=='1'){// we have char array so that is why we compare the one as char.char is only compare with char.
                count++;
            }
        }
        System.out.println(n);
        System.out.println(binary);
        System.out.println(count);
    }
}
    

