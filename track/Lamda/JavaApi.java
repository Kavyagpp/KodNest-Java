import java.util.*;

public class JavaApi {
    public static void main(String[] args) {
        ArrayList<Integer> marks = new ArrayList();
        marks.add(10);
        marks.add(20);
        marks.add(30);
        marks.add(40);
        marks.add(50);
        System.out.println(marks);
        marks.stream();
        .filter(mark-> mark>50);
        .forEach(mark -> System.out.println(marks));    
    }
}