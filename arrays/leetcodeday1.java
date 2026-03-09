class leetcodeday1{
    public static int sumproduct(int num){
int sum=0;
int product=1;
int r=0;
while(num!=0){
r=num%10;
num=num/10;
sum=sum+r;
product=product*r;

}

    return product-sum;
}
    public static void main(String args[]){
        System.out.println(sumproduct(234));
    }
}


