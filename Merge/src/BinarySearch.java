import java.util.Arrays;

public class BinarySearch {

    // return the index of the key in the sorted array a[]; -1 if not found
    public static int search(String key, String[] a) {
        // write your code
        return -1;
    }
   public static int search(String key, String[] a, int low, int high) {
        if (low > high) {
            return -1;
        }
        int mid = (low + high) / 2;
        if (a[mid].equals(key)) {
            return mid;
        }
        else if (a[mid].compareTo(key) < 0)
        {
            return search(key, a, low, mid - 1);
        } else {
            return search(key, a, mid + 1, high);
       }
   }

    public static void main(String[] args) {
        String[] arr = {"A", "B", "C", "D", "E", "F", "G"};
        Arrays.sort(arr);

        String key = "D";
        System.out.println(search(key, arr));
    }
}
