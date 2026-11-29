import java.util.Scanner;

/*Given an array arr[] with indices ranging from 0 to arr.size() - 1, rearrange the elements so that the value at each index i becomes i. If the value i is not present in the array, place -1 at index i.

Note: The array does not contain any duplicate non-negative values.

Examples:

Input: arr[] = [-1, -1, 6, 1, 9, 3, 2, -1, 4, -1]
Output: [-1, 1, 2, 3, 4, -1, 6, -1, -1, 9]
Explanation: In range 0 to 9, all except 0, 5, 7 and 8 are present. Hence, we print -1 instead of them.
Input: arr[] = [0, 1, 2, 3, 4, 5] 
Output: [0, 1, 2, 3, 4, 5]
Explanation: In range 0 to 5, all number are present. */
public class arrayEasy30 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);

        System.out.println("Enter size of array :: ");
        int size = cin.nextInt();
        int arr[] = new int[size];
        System.out.println("Write element in array :: ");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = cin.nextInt();
        }

        System.out.println("Rearrange array---------->");
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > -1) {
                int swap = arr[arr[i]];
                arr[arr[i]] = arr[i];
                arr[i] = swap;

            }

        }

        for (int j = 0; j < arr.length; j++) {
            if (arr[j] != j) {
                arr[j] = -1;
            }

        }

        for (int x : arr) {
            System.out.println(x);
        }
        cin.close();
    }
}
