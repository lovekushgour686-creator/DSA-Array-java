import java.util.Arrays;
import java.util.Scanner;

/*Given an array, arr[] of positive integers. Find the third largest element in it. Return -1 if the third largest element is not found.

Examples:

Input: arr[] = [2, 4, 1, 3, 5]
Output: 3
Explanation: The third largest element in the array [2, 4, 1, 3, 5] is 3.
Input: arr[] = [10, 2]
Output: -1
Explanation: There are less than three elements in the array, so the third largest element cannot be determined.
Input: arr[] = [5, 5, 5]
Output: 5
Explanation: In the array [5, 5, 5], the third largest element can be considered 5, as there are no other distinct elements. */
public class arrayEasy36 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);
        System.out.println("Enter size of array :: ");
        int size = cin.nextInt();
        int arr[] = new int[size];
        System.out.println("Write element in array :: ");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = cin.nextInt();
        }
        System.out.println("Find Third largest element :: ");
        Arrays.sort(arr);
        int max = arr[arr.length - 1];
        int j = 2;

        if (arr.length < 3) {
            System.out.println("-1");

        } else {

            for (int i = 1; i < arr.length; i++) {
                if (j <= 3) {
                    if (max > arr[arr.length - 1 - i]) {
                        j++;
                        max = arr[arr.length - 1 - i];
                    } else if (max == arr[arr.length - 1 - i]) {
                        max = arr[arr.length - 1 - i];

                        j++;
                    }
                } else {
                    break;
                }

            }
              System.out.println(max);
        }
      
        cin.close();
    }
}
