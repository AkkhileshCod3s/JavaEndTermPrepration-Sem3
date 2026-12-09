import java.util.*;

public class RemoveDuplicateAndPreserveOrder {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(5);
        list.add(2);
        list.add(8);
        list.add(2);
        list.add(10);
        list.add(5);
        list.add(15);
        list.add(8);

        LinkedHashSet<Integer> uniqueSet = new LinkedHashSet<>(list);
        System.out.println("Unique elements: " + uniqueSet);

        int count = 0;
        for (Integer num : uniqueSet) {
            count++;
        }
        System.out.println(count);
        
    }
}