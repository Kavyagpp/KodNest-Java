import java.util.*;

public class TakingUserInput {
    public static void main(String[] args) {
        ArrayList<Integer> al = new ArrayList();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n:");
        int n = sc.nextInt();
        System.out.println("Enter the elemnt:");
        for (int i = 0; i <= n; i++) {
            int ele = sc.nextInt();
            al.add(ele);
        }
        System.out.println("ArrayList: " + al);
        System.out.println();
        System.out.println("Traverse using For Loop");
        for(int i = 0; i <= al.size() - 1; i++) {
            System.out.println(al.get(i) + "");
        }
        System.out.println();
        System.out.println("traverse suing advanced for loop");
        for(Object x: al) {
            System.out.println(x + "";)
        }
    }
}