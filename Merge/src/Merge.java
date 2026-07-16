public class Merge {

    private static void merge(Comparable[] a, Comparable[] aux, int lo, int mid, int hi) {

    }

    public static void sort(Comparable[] a, Comparable[] aux, int lo, int hi) {
        ;
    }

    public static void sort(Comparable[] a) {
        ;
    }
    public static void isSorted(Comparable[] a) {
        ;
    }

    /***************************************************************************
     *  Test client.
     ***************************************************************************/
    public static void main(String[] args) {
        String[] a = {"B", "C", "F", "G", "D", "A", "E"};
        Merge.sort(a);
        assert isSorted(a);
        for (int i = 0; i < a.length; i++) {
            StdOut.print(a[i] + " ");
        }
        StdOut.println();
    }

}