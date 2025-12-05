import java.util.Arrays;

public class H2_main {
 public static void main(String[] args) {
    int[] a = {2, 7, 1, 9};
    int[] b = {2,7,1,9};
    int[] result = change(a, b, 3, 2);
     System.out.println(Arrays.toString(result));
 }

    public static int[] change(int[] a, int[] b, int start, int end) {

        
        if (end <= start) {
            return new int[0];
        }

       
        boolean identical = Arrays.compare(a, b) == 0;

        if (!identical) {
            return Arrays.copyOf(a, a.length);
        }

       
        int[] sorted = Arrays.copyOf(a, a.length);
        Arrays.sort(sorted);

        return Arrays.copyOfRange(sorted, start, end);
    }
}