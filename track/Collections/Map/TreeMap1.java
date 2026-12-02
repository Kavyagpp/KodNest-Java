
import java.util.*;

class TreeMap1 {

    public static void main(String[] args) {
        TreeMap<Integer, String> hm = new TreeMap();
        hm.put(39, "ravi");
        hm.put(10, "kiran");
        hm.put(29, "anu");
        System.out.println(hm);

        System.out.println("enhanced for loop");
        for (Map.Entry<Integer, String> entry : hm.entrySet()) {
            System.out.println(entry.getKey() + " = " + entry.getValue());
        }

    }
}
