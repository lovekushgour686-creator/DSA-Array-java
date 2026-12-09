/*Given an array of integers arr[]. You have to find the Inversion Count of the array. Inversion count is the number of pairs of elements (i, j) such that i < j and arr[i] > arr[j].

Examples:

Input: arr[] = [2, 4, 1, 3, 5]
Output: 3
Explanation: The sequence 2, 4, 1, 3, 5 has three inversions (2, 1), (4, 1), (4, 3).
Input: arr[] = [2, 3, 4, 5, 6]
Output: 0
Explanation: As the sequence is already sorted so there is no inversion count.
Input: arr[] = [10, 10, 10]
Output: 0
Explanation: As all the elements of array are same, so there is no inversion count. */

import java.util.Scanner;

public class arrayEasy40 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);
        System.out.println("Enter size of array :: ");
        int s = cin.nextInt();
        int arr[] = new int[s];
        System.out.println("Write element in array :: ");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = cin.nextInt();
        }
        int count = 0;

        System.out.println("Count inversion :::-----------> ");
        int f = 0;
        int l = f + 1;
        while (f < arr.length - 1) {
            if (f < l) {
                if (arr[f] > arr[l]) {
                    count++;
                }
            }

            if (f < l && arr.length > l) {
                l++;
            }
            if (l == arr.length && f < arr.length) {
                f += 1;
                l = f + 1;
            }

        }
        System.out.println(count);
        cin.close();
        
    }
}
