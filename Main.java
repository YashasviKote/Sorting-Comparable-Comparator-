import java.util.ArrayList;
import java.util.Collections;

public class Main {

    public static void main(String[] args) {

        ArrayList<Student> list = new ArrayList<>();

        list.add(new Student("Ravi", 85));
        list.add(new Student("Anita", 92));
        list.add(new Student("Kiran", 78));

        System.out.println("Original List:");
        System.out.println(list);

        // Sort by marks (Comparable)
        Collections.sort(list);
        System.out.println("\nSorted by Marks:");
        System.out.println(list);

        // Sort by name (Comparator)
        Collections.sort(list, new NameComparator());
        System.out.println("\nSorted by Name:");
        System.out.println(list);
    }
}
