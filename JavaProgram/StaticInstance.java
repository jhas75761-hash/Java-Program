public class StaticInstance {
    static String collegeName = "ABC College";
    String studentName;
    void StaticInstanceStudent(String name){
        studentName=name;
    }
    void display(){
        System.out.println("student name:"+studentName+"-"+"college name="+collegeName);}
        
    public static void main(String[] args) {
        StaticInstance s1=new StaticInstance();
        StaticInstance s2=new StaticInstance();
        StaticInstance s3=new StaticInstance();
        s1.StaticInstanceStudent("aa");
        s2.StaticInstanceStudent("bb");
        s3.StaticInstanceStudent("cc");

        s1.display();
        s2.display();
        s3.display();
    }

    
}
