// wap to reverse alternate elements of an array
// public class Question {
//     public static void main(String[] args) {
//         int[] arr = {1, 2, 3, 4, 5};
//         int n = arr.length;

        
//         for (int i = 0; i < n / 2; i += 2) {
//             if (i + 1 < n) {
//                 int temp = arr[i];
//                 arr[i] = arr[n - i - 1];
//                 arr[n - i - 1] = temp;
//             }
//         }

        
//         for (int i : arr) {
//             System.out.print(i + " ");
//         }
//     }
// }

//wap to reverse the array in chunk of K size 
public class ReverseInChunks {

    // Function to reverse elements in chunks
    static void reverseInGroups(int[] arr, int n, int k) {
        for (int i = 0; i < n; i += k) {
            int left = i;
            int right = Math.min(i + k - 1, n - 1);

            // Reverse sub-array from left to right
            while (left < right) {
                int temp = arr[left];
                arr[left] = arr[right];
                arr[right] = temp;
                left++;
                right--;
            }
        }
    }

    // Function to print array
    static void printArray(int[] arr) {
        for (int value : arr)
            System.out.print(value + " ");
        System.out.println();
    }

    // Main method
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9};
        int k = 3;
        int n = arr.length;

        reverseInGroups(arr, n, k);
        printArray(arr);
    }
}





