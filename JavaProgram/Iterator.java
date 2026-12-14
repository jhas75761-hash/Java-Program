
import java.util.ArrayList;

import java.util.List;
public class Iterator {
    public static void main(String[] args) {

List<String> names = new ArrayList<>();
names.add("Alice");
names.add("Bob");

java.util.Iterator<String> iterator = names.iterator();

while (iterator.hasNext()) {
    String name = iterator.next();
    System.out.println(name);
    }}}