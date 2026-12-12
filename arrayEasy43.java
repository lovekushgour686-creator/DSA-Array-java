/*Design an efficient approach to remove duplicates from a sorted array using Two Pointers. */

import java.util.Scanner;

public class arrayEasy43 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);

        System.out.println("Enter size of array :: ");
        int size = cin.nextInt();

        int arr[] = new int[size];

        System.out.println("Write element in array :: ");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = cin.nextInt();
        }

        System.out.println("Remove Duplicates Using Two Pointer ::----------> ");

        int firstpointer = 0;

        for (int secondpointer = 0; secondpointer < arr.length; secondpointer++) {
            if (arr[firstpointer] != arr[secondpointer]) {
                firstpointer++;
                arr[firstpointer] = arr[secondpointer];
            }
        }
        // Print all Non-duplicates Element :-------
        for (int d = 0; d <= firstpointer; d++) {
            System.out.println(arr[d]);
        }
        cin.close();
    }
}
