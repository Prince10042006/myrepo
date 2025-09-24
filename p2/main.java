//WAP to insert an element into the array list at the first position.
import java.util.ArrayList;
public class main {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();
        list.add("B");
        list.add("C");
        list.add(0, "A");

        System.out.println(list);
    }
}
