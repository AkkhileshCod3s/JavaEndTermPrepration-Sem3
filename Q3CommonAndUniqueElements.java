import java.util.*;

public class Q3CommonAndUniqueElements {

    public static void findCommonAndUnique(ArrayList<Integer> first,ArrayList<Integer> second) {
        ArrayList<Integer> list = new ArrayList<>();
        for (Integer num : first) {
            if (second.contains(num)) {
                list.add(num);
            }
        }
        System.out.println("Common: " + list);
        System.out.print("First: ");
        for (Integer num : first) {
            System.out.print(num + " ");
        }
        System.out.println();
        System.out.print("Second: ");
        for (Integer nums : second) {
            System.out.print(nums + " ");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        ArrayList<Integer> first = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            first.add(sc.nextInt());
        }

        int m = sc.nextInt();
        ArrayList<Integer> second = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            second.add(sc.nextInt());
        }

        findCommonAndUnique(first, second);
    }
}