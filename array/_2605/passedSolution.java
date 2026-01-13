package array._2605;

import java.util.*;

public class passedSolution {

    public static void main(String[] args) {
        int[] nums1 = { 3, 5, 2, 6 };
        int[] nums2 = { 3, 1, 7 };
        System.out.println(minNumber(nums1, nums2));

    }

    public static int minNumber(int[] nums1, int[] nums2) {
        Arrays.sort(nums1);
        Arrays.sort(nums2);

        if (nums1[0] == nums2[0])
            return nums1[0];
        else {
            int i = 0, j = 0;
            while (i < nums1.length && j < nums2.length) {
                if (nums1[i] == nums2[j])
                    return nums1[i];
                if (nums1[i] > nums2[j]) {
                    j++;
                } else
                    i++;
            }
            if (Integer.parseInt(nums1[0] + "" + nums2[0]) < Integer.parseInt(nums2[0] + "" + nums1[0]))
                return Integer.parseInt(nums1[0] + "" + nums2[0]);
            else
                return Integer.parseInt(nums2[0] + "" + nums1[0]);

        }
    }

}
