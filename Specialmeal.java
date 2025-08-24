import java.util.*;
class CookFood{
    int order1(int rice,int curry){
        return rice+curry;
    }
    int order1(int rice2,int curry2,int chicken){
        return rice2+curry2+chicken;
    }
    double order1(double juice1,double juice2){
        return juice1+juice2;
    }
}
public class Specialmeal{
  public static void main(String[] args ){
    Scanner sc=new Scanner(System.in);
     CookFood i=new CookFood();
     int rice=sc.nextInt();
     int curry=sc.nextInt();
     int chicken=sc.nextInt();
     int rice2=sc.nextInt();
     int curry2=sc.nextInt();
     double juice1=sc.nextDouble();
     double juice2=sc.nextDouble();
     System.out.println("Simple Meal(2 items): "+ i.order1(rice,curry));
     System.out.println("Special Meal(3 items): "+ i.order1(rice2,curry2,chicken));
     System.out.println("Juice Mix(2 items): "+ i.order1(juice1,juice2));

  }
}