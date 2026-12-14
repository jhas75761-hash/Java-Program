import java.util.Scanner;

public class Validation {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter the roll no:");
        int rollNo = sc.nextInt();
        System.out.println("enter the marks :");
        double marks = sc.nextDouble();
        if (rollNo>0&&marks>=0&&marks<=100){
            System.out.println("valid data");
            System.out.println("roll no"+rollNo);
            System.out.println("marks"+marks);
        }else{
            System.out.println("invalid data");

        }
        sc.close();

        
    }
}
