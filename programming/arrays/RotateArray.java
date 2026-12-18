import java.util.Scanner;

public class RotateArray {

    public static void reverse(int[] a, int start, int end) {
        while (start < end) {
            int temp = a[start];
            a[start] = a[end];
            a[end] = temp;

            start++;
            end--;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] a = new int[n];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        System.out.print("Enter k: ");
        int k = sc.nextInt();

        if (n > 0) {
            k = k % n;

            reverse(a, 0, n - 1);
            reverse(a, 0, k - 1);
            reverse(a, k, n - 1);
        }

        System.out.println("Rotated array:");
        for (int i = 0; i < n; i++) {
            System.out.print(a[i] + " ");
        }

        sc.close();
    }
}



// class Solution {
//     public void rotate(int[] nums, int k) {

//         int n = nums.length;
//         k = k % n;

//         // Reverse the entire array
//         reverse(nums, 0, n - 1);

//         // Reverse the first k elements
//         reverse(nums, 0, k - 1);

//         // Reverse the remaining elements
//         reverse(nums, k, n - 1);
//     }

//     public void reverse(int[] nums, int start, int end) {

//         while (start < end) {
//             int temp = nums[start];
//             nums[start] = nums[end];
//             nums[end] = temp;

//             start++;
//             end--;
//         }
//     }
// }
