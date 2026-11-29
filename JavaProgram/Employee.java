public class Employee {
    public static void main(String[] args) {
        Employee e1=new Employee();
        e1.name="priti";
        e1.id=1;
        e1.salary=10000;
  
        Employee e2=new Employee();
        e2.name="Ananya";
        e2.id=2;
        e2.salary=20000;

        e1.display();
        e2.display();}
        String name;
        int id;
        int salary;
        void display(){
            System.out.println("name:"+name);
            System.out.println("id:"+id);
            System.out.println("salary:"+salary);
            System.out.println("-------------");
    }
    
}
