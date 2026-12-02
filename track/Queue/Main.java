public class Main {
    public static void main(String[] args) {

        int queue[] = new int[5];
        int front = 0;
        int rear = 0;

        // Insertion
        queue[rear++] = 10;
        queue[rear++] = 20;
        queue[rear++] = 30;

        for (int i = front; i < rear; i++) {
            System.out.println(queue[i]);
        }
        System.out.println("Size: " + (rear - front));

        // Deletion
        front++;
        for (int i = front; i < rear; i++) {
            System.out.println(queue[i]);
        }
        System.out.println("Size: " + (rear - front));
    }
}
