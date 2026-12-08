import java.util.*;

/*Given two integer arrays a[] and b[], return an array containing all elements common to both arrays in sorted order.

If an element appears multiple times in both arrays, it should appear in the output as many times as it is common to both arrays.

Example:

Input: a[] = [3, 4, 2, 2, 4] , b[] = [3, 2, 2, 7]
Output: [2, 2, 3]
Explanation: The common elements in sorted order are 2, 2, 3.
Input: a[] = [3, 6, 1, 7, 9, 8, 2, 2] , b[] = [9, 7, 3, 4, 9]
Output: [3, 7, 9]
Explanation: The common elements in sorted order are 3, 7, 9. */
public class arrayEasy39 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);
        System.out.println("Enter size1 of array :: ");
        int s1 = cin.nextInt();
        int a[] = new int[s1];
        System.out.println("Enter size2 of array :: ");
        int s2 = cin.nextInt();
        int b[] = new int[s2];
        ArrayList<Integer> List38 = new ArrayList<>();
        System.out.println("Write element in array1 :: ");
        for (int i = 0; i < a.length; i++) {
            a[i] = cin.nextInt();
        }
        System.out.println("Write element in array2 :: ");
        for (int i = 0; i < b.length; i++) {
            b[i] = cin.nextInt();

        }
        Arrays.sort(a);
        Arrays.sort(b);
        int i = 0;
        int j = 0;
       
        while (i < a.length && j < b.length) {

            if (a[i] == b[j]) {
                List38.add(a[i]);
                i++;
                j++;

            }

            if (a[i] < b[j]) {
                i++;
            } else if (a[i] > b[j]) {
                j++;
            }
        }

       
        System.out.println(List38);
        cin.close();
    }

}
