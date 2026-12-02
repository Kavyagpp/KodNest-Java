
import java.util.HashMap;

class Demo {

    public static void main(String[] args) {
        HashMap<Integer, String> hm = new HashMap();
        hm.put(1, "kavya");
        hm.put(2, "shravana");
        hm.put(3, "vaishu");
        hm.put(4, "roshal");
        hm.put(5, "akhila");
        System.out.println(hm);
    }
}

class Student {

    int roll;
    String name;
    double marks;

    Student(int roll, String name, double marks) {
        this.roll = roll;
        this.name = name;
        this.marks = marks;
    }

    @Override
    public String toString() {
        return roll + " " + name + " " + marks;
    }

}
