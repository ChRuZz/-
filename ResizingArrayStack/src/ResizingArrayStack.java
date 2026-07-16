import java.util.NoSuchElementException;

public class ResizingArrayStack {
    private String[] items;     // array of strings
    private int n = 0;          // number of elements on stack

    // create an empty stack
    public ResizingArrayStack() {
        items = new String[2];
    }

    public boolean isEmpty() {
        return n == 0;
    }

    public int size() {
        return n;
    }

    // resize the underlying array holding the elements
    private void resize(int capacity) {
        assert capacity >= n;
        String[] temp = new String[capacity];
        for (int i = 0; i < n; i++)
            temp[i] = items[i];
        items = temp;
    }

    // push a new item onto the stack
    public void push(String item) {
        if (n == items.length) resize(2*items.length);  // double array length if necessary
        items[n++] = item;                              // add item
    }

    // delete and return the item most recently added
    public String pop() {
        if (isEmpty()) throw new NoSuchElementException("Stack underflow");
        String item = items[n-1];
        items[n-1] = null;        // to avoid loitering
        n--;
        // shrink size of array if necessary
        if (n > 0 && n == items.length/4) resize(items.length/2);
        return item;
    }


    /***************************************************************************
     * Test routine.
     ***************************************************************************/
    public static void main(String[] args) {
        ResizingArrayStack stack = new ResizingArrayStack();
        for (int i = 0; i < 10; i++) {
            stack.push("item<"+i+">");
        }

        while(!stack.isEmpty()) {
            String s = stack.pop();
            System.out.println("pop: "+s);
        }
    }
}