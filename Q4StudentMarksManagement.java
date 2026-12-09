import java.util.*;

public class Q4StudentMarksManagement {

    public static void manageStudentMarks(
            ArrayList<Integer> list, Scanner sc, int q) {

        for (int i = 0; i < q; i++) {
            String op = sc.next();

            if (op.equals("ADD")) {
                list.add(sc.nextInt());
            } else if (op.equals("UPDATE")) {
                int idx = sc.nextInt();
                int val = sc.nextInt();
                list.set(idx, val);
            } else if (op.equals("REMOVE")) {
                list.remove(sc.nextInt());
            } else if (op.equals("GET")) {
                System.out.println(list.get(sc.nextInt()));
            } else if (op.equals("SIZE")) {
                System.out.println(list.size());
            }
        }

        System.out.print("Final List:");
        for (int mark : list) {
            System.out.print(" " + mark);
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        ArrayList<Integer> list = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            list.add(sc.nextInt());
        }

        int q = sc.nextInt();

        manageStudentMarks(list, sc, q);
    }
}
