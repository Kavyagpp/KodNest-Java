
import java.util.*;

class LinkedHashMapDemo {

    public static void main(String[] args) {
        LinkedHashMap<Integer, String> hm = new LinkedHashMap();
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
