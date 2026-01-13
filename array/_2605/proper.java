package array._2605;

public class proper {

    public static void main(String[] args) {
        int[] nums1 = { 3, 5, 2, 6 };
        int[] nums2 = { 3, 1, 7 };
        System.out.println(minNumber(nums1, nums2));

    }

    public static int minNumber(int[] nums1, int[] nums2) {
        boolean[] seen = new boolean[10];

        for (int d : nums1)
            seen[d] = true;

        int commonMin = 10;
        for (int d : nums2) {
            if (seen[d]) {
                commonMin = Math.min(commonMin, d);
            }
        }

        if (commonMin != 10)
            return commonMin;

        int min1 = 10, min2 = 10;
        for (int d : nums1)
            min1 = Math.min(min1, d);
        for (int d : nums2)
            min2 = Math.min(min2, d);

        return Math.min(min1 * 10 + min2, min2 * 10 + min1);
    }
}
