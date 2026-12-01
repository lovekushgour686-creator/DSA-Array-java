import java.util.Scanner;

/*
Given an array arr[] of integers, where each element arr[i] represents the number of pages in the i-th book. You also have an integer k representing the number of students. The task is to allocate books to each student such that:

Each student receives atleast one book.
Each student is assigned a contiguous sequence of books.
No book is assigned to more than one student.
All books must be allocated.
The objective is to minimize the maximum number of pages assigned to any student. In other words, out of all possible allocations, find the arrangement where the student who receives the most pages still has the smallest possible maximum. If it is not possible to allocate books to all students, return -1;

Examples:

Input: arr[] = [12, 34, 67, 90], k = 2
Output: 113
Explanation: Allocation can be done in following ways:
=> [12] and [34, 67, 90] Maximum Pages = 191
=> [12, 34] and [67, 90] Maximum Pages = 157
=> [12, 34, 67] and [90] Maximum Pages = 113.
The third combination has the minimum pages assigned to a student which is 113.
Input: arr[] = [15, 17, 20], k = 5
Output: -1
Explanation: Since there are more students than total books, it's impossible to allocate a book to each student. 
*/
public class arrayEasy31 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);

        System.out.println("Enter size of array :: ");
        int size = cin.nextInt();
        int arr[] = new int[size];
        System.out.println("Write element in array :: ");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = cin.nextInt();
        }
        System.out.println("Allocate Minimum Pages ::------------ > ");
        int f = 0;
        int s = 0;
        System.out.println("Enter student :: ");
        int k = cin.nextInt();

        if (arr.length >= k) {

            for (int i = 0; i < arr.length; i++) {
                f = (int) Math.max(f, arr[i]);
                s += arr[i];
            }

            int found = s;

            while (f <= s) {
                int half = f + (s - f) / 2;

                int student = 1;
                int page = 0;
                for (int i = 0; i < arr.length; i++) {
                    if (page + arr[i] <= half) {
                        page += arr[i];
                    } else {
                        student++;
                        page = arr[i];
                    }
                }

                if (student <= k) {
                    found = half;
                    s = half - 1;
                } else {
                    f = half + 1;
                }

            }
            System.out.println(found);

        } else {
            System.out.println(-1);
        }
        cin.close();

    }
}
