
import java.util.List;
import java.util.stream.Collectors;

public class StreamCollection {
    public static void main(String[] args) {

        List<String> names = List.of("John", "Alice", "Bob","Anshika", "David", "Amit", "Eve");

        List<String> nameStartingWithA = names.stream()
                .filter(name -> name.startsWith("A"))
                .sorted()
                .collect(Collectors.toList());

        System.out.println("Names starting with A: " + nameStartingWithA);
    }
}
