import java.util.Arrays;
public class aastring {
    public static void main(String args[]){
        /*String str="hello";
        String str2=new String("hello");
        System.out.println(System.identityHashCode(str));
        System.out.println(System.identityHashCode(str2));
        str=str+"world";
        System.out.println(System.identityHashCode(str));/* */

        /*String a="java";
        String b="java";
        String c=new String("java");
        System.out.println(a==b);
        System.out.println(a==c);
        System.out.println(a.equalsIgnoreCase(c));/* */

        String name="Java Programming";
        System.out.println(name.length());
        System.out.println(name.charAt(2));
        System.out.println(name.trim());
        System.out.println(name.toUpperCase());
        System.out.println(name.substring(2));
        System.out.println(name.contains("prog"));
        System.out.println(name.startsWith("Ja"));
        System.out.println(name.endsWith("ing"));
        System.out.println(name.indexOf('a'));
        System.out.println(name.replace("Java","python"));
        String[]parts=name.trim().split(" ");
        System.out.println(Arrays.toString(parts));
        String joined=String.join("2025","10","02");
        System.out.println(joined);

        StringBuilder kc=new StringBuilder("Hello");
        System.out.println("Initial:"+kc);
        kc.append("World");
        System.out.println("After append:"+kc);
        kc.insert(5,"Java");
        System.out.println("After insert:"+kc);
        kc.replace(0,5,"hi");
        System.out.println("After replace:"+kc);
        kc.delete(3,8);
        System.out.println("after delete:"+kc);
        kc.reverse();
        System.out.println("after reverse"+kc);
        System.out.println("capacity:"+kc.capacity());

        /*String s="kesika";
         String[]parts=s.trim().split(" ");
         System.out.println(Arrays.toString(parts));/* */
         
        
        


        

    }

    
}
