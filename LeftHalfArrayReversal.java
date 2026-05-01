 import java.util.Arrays;

/*public class LeftHalfArrayReversal {
    public static void main(String[] args) {
        int[] array = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        System.out.println("Original array: " + Arrays.toString(array));

        reverseLeftHalfArray(array);

        System.out.println("Reversed left half array: " + Arrays.toString(array));
       reverseRightHalfArray(array);

        System.out.println("Reversed right half array: " + Arrays.toString(array));
    }

    public static void reverseLeftHalfArray(int[] arr) {
        int mid = arr.length / 2;
        int left = 0;
        while(left < mid) {
            // Swap elements at left and corresponding position in the left half
            int temp = arr[left];
            arr[left] = arr[mid];
            arr[mid] = temp;
            left++;
            mid--;
        }
    }
    public static void reverseRightHalfArray(int[] arr) {
        int mid = arr.length / 2;
        int n = arr.length-1;
        while(mid < n) {
            // Swap elements at left and corresponding position in the left half
            int temp = arr[mid];
            arr[mid] = arr[n];
            arr[n] = temp;
            mid++;
            n--;
        }
    }
}*/
public class  LeftHalfArrayReversal {
    public static void main(String[] args) {
        int[] array = {1, 2, 3, 2, 4, 5, 4, 6, 7, 5, 1, 2};
        System.out.println("Original array: ");
        printArray(array);

        int[] duplicateCounts = countDuplicates(array);

        System.out.println("Duplicate counts:");
        for (int i = 0; i < duplicateCounts.length; i++) {
            if (duplicateCounts[i] > 1) {
                System.out.println(i + " occurs " + duplicateCounts[i] + " times.");
            }
        }
    }

    public static int[] countDuplicates(int[] arr) {
        int[] duplicateCounts = new int[10];

        for (int i = 0; i < arr.length; i++) {
             duplicateCounts[arr[i]] += 1;
        }

        return duplicateCounts;
    }

    public static void printArray(int[] arr) {
        System.out.print("[");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }
}

