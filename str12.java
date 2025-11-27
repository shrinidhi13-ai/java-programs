
import java.util.*;
public class str12{
    public static void main(String[] args) {
        String a="Hello";
        String b="hello";
        System.out.println(b.toUpperCase());
        System.out.println(b.toLowerCase());
        System.out.println(b.length());
        System.out.println(b.charAt(1));

        if(a.equals(b)){
            System.out.println("both the strings are equal");
        }else{
            System.out.println("they are not equal");
        }
        Scanner sc= new Scanner(System.in);
        System.out.println("enter the 2 strings: ");
        String s1=sc.nextLine();
        String s2=sc.nextLine();

        if(s1.equals(s2)){
            System.out.println("entered strings are equal");

        }else{
            System.out.println("entered strings are not equal");
        }
        sc.close();

    }
}