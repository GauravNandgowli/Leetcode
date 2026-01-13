package array._2605;

import java.util.ArrayList;
import java.util.List;

public class concept {

    public static void main(String[] args) {
        int[] A = { 3, 5, 2, 6 };
        int[] B = { 3, 1, 7 };
        System.out.println(hasIntersection(A, B));

    }

    public static boolean hasIntersection(int[] A, int[] B) {

        boolean[] seen = new boolean[10];
        List<Integer> result = new ArrayList<>();

        // Mark elements from A
        // for (int x : A) {
        // seen[x] = true;
        // }
        // Mark elements from A
        for (int i = 0; i < A.length; i++) {
            int x = A[i];
            seen[x] = true;
        }

        // Check elements from B
        // for (int y : B) {
        // if (seen[y]) {
        // return true; // intersection found
        // }
        // }
        // Check elements from B
        for (int j = 0; j < B.length; j++) {
            int y = B[j];
            if (seen[y]) {
                result.add(y);
                seen[y] = false; // prevents duplicates in result
                // return true; // intersection found
            }
        }

        return false; // no intersection
    }

}
