package array._28;

import java.util.*;

public class passedSolution {

    public static void main(String[] args) {
        String haystack = "sadbutsad";
        String needle = "sad";
        System.out.println(strStr(haystack, needle));

    }

    public static int strStr(String haystack, String needle) {
        int i = 0, j = 0;
        StringBuilder aggr = new StringBuilder();

        while (j < haystack.length()) {
            aggr = aggr.append(haystack.charAt(j));

            System.out.println(aggr);

            if (aggr.length() == needle.length()) {
                System.out.println("heool");
                if (aggr.toString().equals(needle)) {
                    return i;
                }
            }
            if (aggr.length() > needle.length() - 1) {
                aggr.deleteCharAt(0);
                i++;
            }

            j++;

        }
        return -1;
    }

}
