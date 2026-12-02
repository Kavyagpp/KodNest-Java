
import java.util.*;

public class StudentApp {

    public static void main(String[] args) {
        Student s1 = new Student(11, "kavya", 99.4);
        Student s2 = new Student(12, "Shravana", 89.9);
        Student s3 = new Student(13, "Vaishu", 98.0);

        HashMap hm = new HashMap();
        hm.put(1, s1);
        hm.put(2, s2);
        hm.put(3, s3);
        System.out.println(hm);
        System.out.println("Keys............");

        Set res1 = hm.keySet();
        Iterator itr = res1.iterator();
        while (itr.hasNext()) {
            System.out.println(itr.next());
        }

        System.out.println("Values............");
        Collection res2 = hm.values();
        Iterator itr2 = res2.iterator();
        while (itr2.hasNext()) {
            System.out.println(itr2.next());
        }

        System.out.println("Keys-Values............");

        Set res3 = hm.entrySet();
        Iterator itr3 = res3.iterator();
        while (itr3.hasNext()) {
            System.out.println(itr3.next());
        }

        System.out.println(hm.get(1));
        System.out.println(hm.containsKey(2));
        System.out.println(hm.containsKey(10));
        System.out.println(hm.get(10));

    }
}
