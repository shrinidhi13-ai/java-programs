import java.util.*;
class even{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("x:enter the two numbers");
        int n=sc.nextInt();
        if(n%2==0){
            System.out.println("x:the number is even");
        }
        else{
            System.out.println("x:the number is odd");
        }
    }
}