import java.util.*;
class Employee{
    public int id;
    private String n;
    private double s;


    public String getName(){
        return n;
    }
    public void setName(String n){
        this.n=n;
    }
    public double getSalary(){
        if(s<0){
            System.out.println("Invalid Salary!(must be positive)");
            this.s=0.0;
        }
        
       return s;
    }
    public void setSalary(double s){
         
            this.s=s;
        
       
    }
}
public  class Company{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        Employee e=new Employee();
        e.id=sc.nextInt();
        String n=sc.next();
       
        double s=sc.nextDouble();
        e.setSalary(s);
        e.setName(n);
       
        System.out.println("Employee ID: "+e.id);
        System.out.println("Employee Name: "+e.getName());
        System.out.println("Employee Salary: "+e.getSalary());
    }
}