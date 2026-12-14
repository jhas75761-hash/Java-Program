import java.util.ArrayList;
public class ListDemo {
    public static void main(String[] args) {
        ArrayList<String> names = new ArrayList<>();
        names.add("Aman");
        names.add("rahul");
        names.add("neha");
        names.add("aman");
        System.out.println(names);
        System.out.println("First name:"+names.get(0));
        System.out.println("size:"+names.size());
        names.remove("rahul");
        System.out.println(names);
        System.out.println(names.contains("neha"));
    }
    
}
