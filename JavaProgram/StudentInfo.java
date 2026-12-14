import java.util.Scanner;

public class StudentInfo {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter full name:");
        String name = sc.nextLine();
        System.out.println("enter roll no:");
        int rollNo= sc.nextInt();
        System.out.println("enter marks:");
        double marks=sc.nextDouble();

        System.out.println("/student details");
        System.out.println("name:"+name);
        System.out.println("roll no"+rollNo);
        System.out.println("marks"+marks);
        sc.close();
    }
    
}
