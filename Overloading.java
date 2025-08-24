// import java.util.*;
// class calculator{
//     int add(int a,int b){
//         return a+b;
//     }
//     int add(int n,int m,int p){
//         return n+m+p;
//     }
// }

// public class Overloading{
//     public static void main(String[] args){
//         Scanner sc=new Scanner(System.in);
//         calculator c=new calculator();
//         System.out.println(c.add(5,10));
//          System.out.println(c.add(5,10,15));

//     }
// }



import java.util.*;
class calculator{
    double add(double a,double b){
        return a+b;
    }
    double add(double n,double m,double p){
        return n+m+p;
    }
}

public class Overloading{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        calculator c=new calculator();
        double a=sc.nextDouble();
        double b=sc.nextDouble();
        double n=sc.nextDouble();
        double m=sc.nextDouble();
        double p=sc.nextDouble();
        System.out.println(c.add(a,b));
         System.out.println(c.add(n,m,p));

    }
}