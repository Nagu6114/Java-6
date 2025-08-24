import java.util.*;
abstract class Bank{
    
    abstract void s(int n,int m);
}
class Deposit extends Bank{
    @Override
    void s(int n,int m){
        if(n>m){
            System.out.println("insufficent balance ");
            System.out.println("Current balance "+m);
        }else{
            System.out.println("withdraw amount "+n);
            System.out.println("Current balance "+(m-n));

        }
        
    }
}
class Dep extends Bank{
    @Override
    void s(int a,int b){
        System.out.println("deposit"+ a);
        System.out.print("current"+ (a+b));

    }
}



public class Atm {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        Bank e=new Deposit();
        Bank e1=new Dep();
        String sr=sc.nextLine();
        String s=sc.nextLine();
        sc.nextLine();
        int b=sc.nextInt();
        int c=5000;
        
        if(s.equalsIgnoreCase("Deposits") && b>=0){
            e1.s(b,c);
        }else if(s.equalsIgnoreCase("withdraw")&& b>=0){
        e.s(b,c);

        }
        else{
            System.out.println("invalid");
        }
}}