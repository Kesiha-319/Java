/*class leetcodeday3 {
    public static int countoddnumbers(int low,int high){
int i;
for(i=low;i<=high;i++)
if(i%2==1){
    System.out.println(i);
}
  return i;
}  
    public static void main(String args[]){
        countoddnumbers(5,10 );
    }
    
}/* */
class leetcodeday3{
    public static int countodd(int low,int high){
        int count=0;
        for(int i=low;i<=high;i++){
            if(i%2==1){
                   count++;
            }
        }
            return count;
        }
    
    public static void main(String args[]){
        System.out.println(countodd(3,7));
    }
}
//COUNT ODD NUMBERS IN AN INTEGER RANGE(1523)
//Given 2 non negative integer low and high,return count of odd numbers between low and high.