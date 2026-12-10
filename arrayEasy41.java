/*Given an array, arr[] and an integer x, return true if there exists a pair of elements in the array whose absolute difference is x, otherwise, return false.

Examples:

Input: arr[] = [5, 20, 3, 2, 5, 80], x = 78
Output: true
Explanation: Pair (2, 80) have an absolute difference of 78.
Input: arr[] = [90, 70, 20, 80, 50], x = 45
Output: false
Explanation: There is no pair with absolute difference of 45. */

import java.util.Scanner;

public class arrayEasy41 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);
        System.out.println("Enter size of array :: ");
        int s = cin.nextInt();
        int arr[] = new int[s];
        System.out.println("Write element in array :: ");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = cin.nextInt();
        }
        int fp = 0;
        int sp = 0;
        boolean found = false;
        System.out.println("Enter x element :: ");
        int x = cin.nextInt();
        while (fp < arr.length) {
            int d = 0;

            if (fp != sp && sp < arr.length) {
                d = Math.abs(arr[fp] - arr[sp]);
                if (d == x) {
                    found = true;
                    break;
                }
            }
            sp++;
            if (sp >= arr.length && fp < arr.length) {
                sp = 0;
                fp++;
            }

        }
        if (found) {
            System.out.println("True");
        } else {
            System.out.println("False");
        }
        cin.close();
    }
}
