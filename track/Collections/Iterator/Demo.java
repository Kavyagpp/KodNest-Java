import java.util.*;
class Demo {
    public static void main(String[] args) {
        ArrayList<Integer> al = new ArrayList<Integer>();
        al.add(100);
        al.add(50);
        al.add(150);
        al.add(25); 
        al.add(125);
        al.add(75);
        al.add(175);
        al.add(150);

        System.out.println(al);

        System.out.println("Using for loop"); 

        for (int i = 0; i < al.size()-1; i++) {
            System.out.println(al.get(i) + " ");
        }
        System.out.println();
        System.out.println("Using Adv_for loop");

        for(Object x: al) {
            System.out.println();
            System.out.println("Using Iterator.......");

            Iterator<Integer> itr = al.iterator();
            System.out.println(itr.hasNext());
            System.out.println(itr.next());

            while(itr.hasNext()) {
                System.out.println(itr.next() + " ");
            }
        }
    }
}