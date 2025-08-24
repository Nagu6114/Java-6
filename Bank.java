import java.util.*;
abstract class sbi{
    abstract void sound();
}
class withdraw extends sbi{
    @Override

    public void sound(){
        
       
        if(w>balance){
            System.out.println("Insufficient Balance");
             System.out.println("Current Balance"+balance);
        }
        else{
        balance-=w;
        System.out.println("Current Balance"+balance);
        }
    }
}
class deposit extends sbi{
    @Override

    public void sound(){
       
        balance+=d; 
        System.out.println("Deposited: "+balance);
    }
}
public class Bank{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        // sbi s=new sbi();
        sbi a1=new deposit();
        sbi a2=new withdraw();
         int balance=5000;
         int d=sc.nextInt();
          int w=sc.nextInt();
        String str=sc.nextLine().toLowerCase();
        if(str.equals("deposit")){
          a1.sound();
        }
        else{
            
        a2.sound();
        }
    }
}