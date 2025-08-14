/*public class Array {
    public static void main(String[] args) {
        int nums[] = {1, 2, 3, 4, 5};
        System.out.println("Array elements:");
        for (int i = 0; i < nums.length; i++) {
            System.out.println(nums[i]);
        }
        System.out.println("Array length: " + nums.length);
        System.out.println("Array class: " + nums.getClass().getName());
        System.out.println("Array type: " + nums.getClass().getComponentType().getName());
        System.out.println("Array hash code: " + nums.hashCode());
    }
    
}*/

/*import java.util.Arrays;

public class Array {
    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 50};
        System.out.println(Arrays.toString(arr));
    }
}*/

public class Array {
    public static void main(String[] args) {
        int[][] arr = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
        System.out.println("2D Array elements:");
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
}

