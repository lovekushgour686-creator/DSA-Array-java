import java.util.*;
/*Given two integer arrays a[] and b[], find the elements which are present in the first array a[], but not present in the second array b[].

Return the elements in the same order in which they appear in a[].
If there are more occurrences of an element in a[] than in b[], then extra occurrences of this element are NOT considered as missing in b[].
Examples :

Input: a[] = [1, 2, 3, 4, 5, 10], b[] = [2, 3, 1, 0, 5]
Output: [4, 10]
Explanation: 4 and 10 are present in first array, but not in second array.
Input: a[] = [4, 3, 5, 9, 11], b[] = [4, 9, 3, 11, 10]
Output: [5]  
Explanation: Second array does not contain element 5.
Input: a[] = [9], b[] = [7, 9, 4, 9, 9, 9]
Output: []   */

// optimize Problem ;

public class arrayEasy34 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);
        System.out.println("Enter size of array :: ");
        int size = cin.nextInt();
        int a[] = new int[size];
        System.out.println("Write element in array :: ");
        for (int i = 0; i < a.length; i++) {
            a[i] = cin.nextInt();
        }
        System.out.println("Enter size of array :: ");
        int size1 = cin.nextInt();
        int b[] = new int[size1];
        System.out.println("Write element in array :: ");
        for (int i = 0; i < b.length; i++) {
            b[i] = cin.nextInt();
        }
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < b.length; i++) {
            map.put(b[i], 1);
        }
        System.out.println("--------------");

        for (int x : a) {
            if (!map.containsKey(x)) {
                System.out.println(x);
            }
        }
    
        cin.close();
    }

}
