import java.util.*;

public class FindSecondLargestDistinctElement {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Integer> list = new ArrayList<>();
        int n = scanner.nextInt();
        for (int i = 0; i < n; i++) {
            list.add(scanner.nextInt());
        }
        TreeSet<Integer> set = new TreeSet<>(list);
        System.out.println(set.lower(set.last()));
        scanner.close();
    }
}
