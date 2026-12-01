import java.util.HashMap;
import java.util.Map;

public class MapDemo {
    public static void main(String[] args) {
        // Create a HashMap to store key-value pairs
        Map<Integer, String> fruitmap = new HashMap<>();

        // Add key-value pairs to the map
        fruitmap.put( 1, "Apple");
        fruitmap.put( 2, "Banana");
        fruitmap.put( 3, "Cherry");
        fruitmap.put(2,"Pineapple"); 

        // Display the contents of the map
        System.out.println("Map Contents: " + fruitmap);
        System.out.println("Value for key 2: " + fruitmap.get(2));
        System.out.println(fruitmap.containsKey(3));
        System.out.println("Size of the map: " + fruitmap.size());
        for (Map.Entry<Integer, String> entry : fruitmap.entrySet()) {
            System.out.println("Key: " + entry.getKey() + ", Value: " + entry.getValue());
        }
    }
}