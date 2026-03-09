public class leetcode4 {
    public static int missing(int[]nums){
        int n=nums.length;
        int arraysum=0;
        int sum=n*(n+2)/2;
        for(int i=0;i<nums.length;i++)
        arraysum+=nums[i];
    arraysum++;
        return sum-arraysum;
}
    public static void main(String args[]){
int[]nums={3,0,1,5,2,4,7,9};
System.out.println(missing(nums));
    }
}















//given an array nums containing n distinct numbers in the range [0,n],return the only numbers in the range that is missing from the array.
//I/P:nums=[3,0,1]    o/p:2

