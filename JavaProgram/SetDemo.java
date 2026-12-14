import java.util.HashSet;
import java.util.Set;

public class SetDemo {
    public static void main(String[] args) {
        Set<String> courses= new HashSet<>();
        System.out.println(courses.add("java"));
        System.out.println(courses.add("python"));

        System.out.println(courses.add("java"));
        System.out.println("Set"+ courses);
        System.out.println("contains java:"+courses.contains("java"));
        System.out.println("count:"+courses.size());
    }
}
