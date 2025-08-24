import java.util.*;
abstract class Animal{
    abstract void sound();
}
class Dog extends Animal{

    public void sound(){
        System.out.println("Dog barks");
    }
}
class Cat extends Animal{

    public void sound(){
        System.out.println("Cat Meow");
    }
}
public class Abstraction{
    public static void main(String[] args){
        Animal a1=new Dog();
        a1.sound();
        Animal a2=new Cat();
        a2.sound();
    }
}