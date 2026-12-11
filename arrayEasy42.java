import java.util.ArrayList;
import java.util.Scanner;

/**
 * You are given an array arr[] of integers, the task is to find the next
 * greater for each element of the array in order of their appearance in the
 * array. Next greater element of an element in the array is the nearest element
 * on the right which is greater than the current element.
 * If there does not exist next greater of current element, then next greater
 * element for current element is -1.
 * 
 * Examples
 * 
 * Input: arr[] = [1, 3, 2, 4]
 * Output: [3, 4, 4, -1]
 * Explanation: The next larger element to 1 is 3, 3 is 4, 2 is 4 and for 4,
 * since it doesn't exist, it is -1.
 */

public class arrayEasy42 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);
        System.out.println("Enter size of array :: ");
        int num = cin.nextInt();

        int arr[] = new int[num];
        System.out.println("Write element in arrray :: ");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = cin.nextInt();
        }

        System.out.println("Next Greater element -------- > ");

        ArrayList<Integer> list53 = new ArrayList<>();
        int l = 0;
        int r = 1;
        while (l < arr.length) {
            if (arr[l] < arr[r]) {
                list53.add(arr[r]);
                l++;
                r++;
            } else if (arr[l] > arr[r]) {
                if (r == arr.length - 1) {

                    list53.add(-1);
                }

                else if (r < arr.length) {
                    r++;
                }
            } else {
                r++;
            }

            if (l < arr.length && r == arr.length - 1) {

                l++;
                r = l + 1 ;

            }
            if (l < arr.length && r > l )
            {
                break;                
            }

        }
        System.out.println(list53);

        cin.close();
    }

}