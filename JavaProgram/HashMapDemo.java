import java.util.HashMap;
import java.util.Map;

public class HashMapDemo {
    public static void main(String[] args) {

        Map<String, Integer> students = new HashMap<>();

        students.put("Alice", 1);
        students.put("Bob", 2);
        students.put("Charlie", 3);
        students.put("Alice", 4); // replaces value

        System.out.println(students.get("Alice"));
        System.out.println(students.containsKey("Bob"));
        System.out.println(students.size());

        for (Map.Entry<String, Integer> entry : students.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }
}
