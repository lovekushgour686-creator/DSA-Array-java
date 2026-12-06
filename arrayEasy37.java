/*Given two sorted arrays a[] and b[] of equal size, find and return the median of the combined array after merging them into a single sorted array.

Examples:

Input: a[] = [-5, 3, 6, 12, 15], b[] = [-12, -10, -6, -3, 4]
Output: 0
Explanation: The merged array is [-12, -10, -6, -5, -3, 3, 4, 6, 12, 15]. So the median of the merged array is (-3 + 3) / 2 = 0.
Input: a[] = [2, 3, 5, 7], b[] = [10, 12, 14, 16]
Output: 8.5
Explanation: The merged array is [2, 3, 5, 7, 10, 12, 14, 16]. So the median of the merged array is (7 + 10) / 2 = 8.5.
Input: a[] = [-5], b[] = [-6]
Output: -5.5
Explanation: The merged array is [-6, -5]. So the median of the merged array is (-6 + -5) / 2 = -5.5. */

import java.util.*;

public class arrayEasy37 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);
        System.out.println("Enter size of array :: ");
        int s1 = cin.nextInt();
        int a[] = new int[s1];
        System.out.println("Enter size of second array :: ");
        int s2 = cin.nextInt();
        int b[] = new int[s2];
        System.out.println("Write element in array first :: ");
        for (int i = 0; i < a.length; i++) {
            a[i] = cin.nextInt();
        }
        System.out.println("Write element in array Second :: ");
        for (int i = 0; i < b.length; i++) {
            b[i] = cin.nextInt();
        }

        int mrg[] = new int[a.length + b.length];
        for (int i = 0; i < mrg.length; i++) {
            if (i < a.length) {
                mrg[i] = a[i];

            } else {
                mrg[i] = b[i - a.length];
            }

        }
        Arrays.sort(mrg);
        double median;
        if ((mrg.length & 1) != 0) {
            median = mrg[mrg.length / 2];
        } else {
            median = (mrg[(mrg.length / 2) - 1] + mrg[mrg.length / 2]) / 2;

        }

        System.out.println(median);
        cin.close();

    }
}
