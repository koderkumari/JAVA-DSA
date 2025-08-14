// import java.util.Arrays;
// import java.util.Collections;

// public class Reverse {
//     public static void main(String[] args) {
//         Integer[] arr = {1, 2, 3, 4, 5};
//         Collections.reverse(Arrays.asList(arr));
//         System.out.println(Arrays.toString(arr)); // Output: [5, 4, 3, 2, 1]
//     }
// }
//WAP to reverse the elements of an array
public class Reverse {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        int n = arr.length;

        // Swap elements to reverse
        for (int i = 0; i < n / 2; i++) {
            int temp = arr[i];
            arr[i] = arr[n - i - 1];
            arr[n - i - 1] = temp;
        }

        // Print reversed array
        for (int i : arr) {
            System.out.print(i + " ");
        }
    }
}
