import java.util.*;
class Animal{
    void sound(){
        System.out.println("Animal Makes Sound ");
    }
}
class Dog extends Animal{
    @Override
    void sound(){
        System.out.println("Dog barks\uD83D\uDC36");
    }

}
class Cat extends Animal{
    @Override
    void sound(){
        System.out.println("cat meow");
    }

}
class Lion extends Animal{
    @Override
    void sound(){
        System.out.println("Lion Roars");
    }

}
public class Overidding{
    public static void  main(String[] args){
        Scanner sc=new Scanner(System.in);
    
        int n=sc.nextInt();
        sc.nextLine();
        for(int i=1;i<=n;i++){
        String animal=sc.nextLine();
        
        Animal a=null;
        if(animal.equalsIgnoreCase("dog")){
            a=new Dog();
        }
        else if(animal.equalsIgnoreCase("cat")){
            a=new Cat();
        }
        else if(animal.equalsIgnoreCase("Lion")){
            a=new Lion();
        }
        else if(animal.equalsIgnoreCase("Animal")){
            a=new Animal();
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