import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ListDemo {
    public static void main(String[] args) {
        List<String> names= new ArrayList<>();

        names.add("Asha");
        names.add("Rahul");
        names.add("Nishant");
        names.add("Asha");

        System.out.println(names);
        System.out.println("First " + names.get(0));
        System.out.println("Size"+names.size());
        names.set(1,"Rohan");
        names.remove("Nishant");
        System.out.println(names);
        System.out.println("Has Asha"+ names.contains("Asha"));

        Iterator<String> iterator = names.iterator();
        while (iterator.hasNext()) {
            String name = iterator.next();
            System.out.println(name);
        }
    }
}