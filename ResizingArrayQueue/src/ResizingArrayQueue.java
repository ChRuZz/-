import java.util.NoSuchElementException;

public class ResizingArrayQueue {
    private String[] q;       // queue elements
    private int n;          // number of elements on queue
    private int first;      // index of first element of queue
    private int last;       // index of next available slot


    public ResizingArrayQueue() {
        q = new String[2];
        n = 0;
        first = 0;
        last = 0;
    }

    public boolean isEmpty() {
        return n == 0;
    }

    /**
     * Returns the number of Strings in this queue.
     * @return the number of Strings in this queue
     */
    public int size() {
        return n;
    }

    // resize the underlying array
    private void resize(int capacity) {
        assert capacity >= n;
        String[] temp = new String[capacity];
        for (int i = 0; i < n; i++) {
            temp[i] = q[(first + i) % q.length];
        }
        q = temp;
        first = 0;
        last  = n;
    }

    /**
     * Adds the String to this queue.
     * @param String the String to add
     */
    public void enqueue(String String) {
        // double size of array if necessary and recopy to front of array
        if (n == q.length) resize(2*q.length);   // double size of array if necessary
        q[last++] = String;                        // add String
        if (last == q.length) last = 0;          // wrap-around
        n++;
    }

    public String dequeue() {
        if (isEmpty()) throw new NoSuchElementException("Queue underflow");
        String String = q[first];
        q[first] = null;                            // to avoid loitering
        n--;
        first++;
        if (first == q.length) first = 0;           // wrap-around
        // shrink size of array if necessary
        if (n > 0 && n == q.length/4) resize(q.length/2);
        return String;
    }



    /**
     * Unit tests the {@code ResizingArrayQueue} data type.
     */
    public static void main(String[] args) {
        ResizingArrayQueue queue = new ResizingArrayQueue();
        for (int i = 0; i < 10; i++) {
            queue.enqueue("item<"+i+">");
        }

        while(!queue.isEmpty()) {
            String s = queue.dequeue();
            System.out.println("dequeue: "+s);
        }
    }

}