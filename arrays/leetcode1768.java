class leetcode1768{
    public static String interpret(String command){
        StringBuilder co=new StringBuilder();
        for(int i=0;i<command.length();i++){
        char ch=command.charAt(i);
        if(ch=='G'){
            co.append('G');

        }else if(ch=='('){
if(command.charAt(i+1)==')')
    co.append('o');
        }else{
            co.append("al");
                i+=1;
        }
        }
    

    return co.toString();       

    }
    public static void main(String args[]){
        System.out.println(interpret("G()(al)"));
    }
}


        