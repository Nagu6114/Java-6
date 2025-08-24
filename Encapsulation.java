import java.util.*;
class Student{
    private String Name;
    private int Age;

    public String getName(){
        return Name;
    }
    public void setName(String Name){
        this.Name=Name;
    }
    public int getAge(){
        return Age;
    }
    public void setAge(int Age){
        if(Age>0){
            this.Age=Age;
        }
        else{
        
         System.out.println("Age Can't be Negative");
        }
    }
}
public  class Encapsulation{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        Student s=new Student();
        String n=sc.nextLine();
        s.setName(n);
        System.out.println("Name: "+s.getName());
        int a=sc.nextInt();
        s.setAge(a);
        System.out.println("Age: "+s.getAge());
    }
}