class Employee {
    int id;
     String name;
      double basicSalary;
          Employee() {
             this(0,"Not Assigned",0); 
            }    
          Employee(int id,String name,double salary) {
                this.id=id; this.name=name; basicSalary=salary;    
            }    
            double calculateSalary() { 
                return basicSalary; 
            }    
            double calculateSalary(double bonus) { 
                return basicSalary+bonus; 
            }    
            void display() {        
                System.out.println(id+" "+name+" Basic: "+basicSalary);    
            } } 
public class Employeeattendance {    
    public static void main(String[] args) {
                Employee e=new Employee(101,"Rahul",30000);        
                e.display();        
                System.out.println(e.calculateSalary());        
                System.out.println(e.calculateSalary(5000));    } } 