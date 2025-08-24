import java.util.*;
class car{
    void sound(){
        System.out.println("Car is racing");
    }
}
class Ferrari extends car{
    @Override
    void sound(){
        System.out.println("Ferrari races with blazing speed");
    }

}
class Lamborghini extends car{
    @Override
    void sound(){
        System.out.println("Lamborghini races with roaring power");
    }

}
class Tesla extends car{
    @Override
    void sound(){
        System.out.println("Tesla races silently with electric power");
    }

}
public class Cars{
    public static void  main(String[] args){
        Scanner sc=new Scanner(System.in);
    
        int n=sc.nextInt();
        
        // sc.nextLine();
         if(n<=0){
            System.out.println("Negative value not exist");
        }
        String [] arr=new String[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.next();
        }
        
         if(n<=0){
             System.out.println("Negative value not exist");
             
         }
        
        if(n>0){
        for(int i=0;i<n;i++){
        String car=arr[i];
        car a=null;
        if(car.equalsIgnoreCase("Car")){
            a=new car();
        }
        else if(car.equalsIgnoreCase("ferrari")){
            a=new Ferrari();
        }
        else if(car.equalsIgnoreCase("lamborghini")){
            a=new Lamborghini();
        }
        else if(car.equalsIgnoreCase("tesla")){
            a=new Tesla();
        }
        else{
            System.out.println("Invalid Input");
        }
        

        if(a!=null){
        a.sound();
        }
        }
        }
        


    }
}

