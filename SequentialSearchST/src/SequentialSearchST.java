public class SequentialSearchST {

    // a helper linked list data type
    private class Node {
        private String key;
        private String value;
        private Node next;


        public Node(String key, String value, Node next)  {
            this.key   = key;
            this.value = value;
            this.next  = next;
        }
    }
    public Node first;
    private int n;

    public SequentialSearchST() {
        // TODO
        first =null;
        n = 0;
    }

    // return number of key-value pairs
    public int size() {
        // TODO
        return n ;
    }

    // does this symbol table contain the given key?
    public boolean contains(String key) {
        // TODO
        return get(key) != null;
    }

    // add a key-value pair, replacing old key-value pair if key is already present
    public void put(String key, String value) {
        // TODO
        for (Node x = first; x != null; x = x.next) {
            if (key.equals(x.key)) {
                x.value = value;
                return;
            }
    }

    // return the value associated with the key, or null if the key is not present
    public String get(String key) {
        // TODO
    }

    /***************************************************************************
     * Test routine.
     ***************************************************************************/
    public static void main(String[] args) {
        SequentialSearchST st = new SequentialSearchST();

        // insert some key-value pairs
        st.put("www.cs.princeton.edu",   "128.112.136.11");
        st.put("www.cs.princeton.edu",   "128.112.136.35");
        st.put("www.princeton.edu",      "128.112.130.211");
        st.put("www.math.princeton.edu", "128.112.18.11");
        st.put("www.yale.edu",           "130.132.51.8");
        st.put("www.amazon.com",         "207.171.163.90");
        st.put("www.simpsons.com",       "209.123.16.34");
        st.put("www.stanford.edu",       "171.67.16.120");
        st.put("www.google.com",         "64.233.161.99");
        st.put("www.ibm.com",            "129.42.16.99");
        st.put("www.apple.com",          "17.254.0.91");
        st.put("www.slashdot.com",       "66.35.250.150");
        st.put("www.whitehouse.gov",     "204.153.49.136");
        st.put("www.espn.com",           "199.181.132.250");
        st.put("www.snopes.com",         "66.165.133.65");
        st.put("www.movies.com",         "199.181.132.250");
        st.put("www.cnn.com",            "64.236.16.20");
        st.put("www.iitb.ac.in",         "202.68.145.210");

        // search for IP addresses given URL
        StdOut.println("size = " + st.size());
        StdOut.println(st.get("www.cs.princeton.edu"));
        StdOut.println(st.get("www.amazon.com"));
        StdOut.println(st.get("www.amazon.edu"));
        StdOut.println();
    }

}