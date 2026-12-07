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
public class arrayEasy38 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);
        System.out.println("Enter size1 of array :: ");
        int s1 = cin.nextInt();
        int a[] = new int[s1];
        System.out.println("Enter size2 of array :: ");
        int s2 = cin.nextInt();
        int b[] = new int[s2];
        ArrayList<Integer> List38 = new ArrayList<>();
        ArrayList<Integer> List038 = new ArrayList<>();
        System.out.println("Write element in array1 :: ");
        for (int i = 0; i < a.length; i++) {
            a[i] = cin.nextInt();
        }
        System.out.println("Write element in array2 :: ");
        for (int i = 0; i < b.length; i++) {
            b[i] = cin.nextInt();
            List38.add(b[i]);
        }

        int i = 0;
        int j = 0;
        boolean c = false;
        while (i < a.length) {

            if (j >= List38.size()) {
                i++;
                j = 0;
                continue;
            }

            if (a[i] == List38.get(j)) {
                List038.add(a[i]);
                i++;
                List38.remove(j);
                c = true;
            }

            if (c) {
                c = false;
                j = 0;
            } else {

                j++;
            }
        }

        Collections.sort(List038);
        System.out.println(List038);
        cin.close();
    }

}
