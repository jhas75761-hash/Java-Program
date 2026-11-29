public class Student {
    public static void main(String[] args) {
        Student s1=new Student();
        s1.name="priti";
        s1.rollNo=1;
        s1.branch="cse";
  
        Student s2=new Student();
        s2.name="Ananya";
        s2.rollNo=2;
        s2.branch="cse";

        s1.display();
        s2.display();}
        String name;
        int rollNo;
        String branch;
        void display(){
            System.out.println("name:"+name);
            System.out.println("rollNo:"+rollNo);
            System.out.println("branch:"+branch);
            System.out.println("-------------");
        }
}