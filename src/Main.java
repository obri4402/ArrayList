import java.util.ArrayList;
import java.util.Collections;

public class Main {
    public static void main(String[] args) {

        // ArrayList = A resizeable array that stores objects (autoboxing)
        //             Arrays are fixed in size, but ArrayLists can change

        //ArrayList<Integer> list = new ArrayList<>(); FOR INTEGERS
        ArrayList<String> fruits = new ArrayList<>();
        fruits.add("Orange");
        fruits.add("Banana");
        fruits.add("Apple");

        //fruits.remove(0); // removing the index 0 first
        fruits.set(1, "Ponkan");
        System.out.println(fruits.get(1)); // then print it .get if you want to print the specific index
        System.out.println(fruits.size());

        Collections.sort(fruits);
        System.out.println(fruits);

        for (String fruit : fruits){
            System.out.println(fruit);
        }

        System.out.println();


        ArrayList<Double> list = new ArrayList<>();
        list.add(3.2);
        list.add(1.4);
        list.add(2.3);

        System.out.println(list);
    }
}
