public class longest_common_prefix {
    public static void main(String[] args) {
        String[] arr = { "dog", "racecar", "car" };
        System.out.println(longestCommonPrefix(arr));
    }

    public static String longestCommonPrefix(String[] strs) {
        int min = strs[0].length();
        for (int i = 1; i < strs.length; i++) {
            if (strs[i].length() > 0) {
                if (strs[i].length() < min)
                    min = strs[i].length();
            }
        }
        int prefixLen = Integer.MAX_VALUE;
        for (int i = 0; i < strs.length - 1; i++) {
            char[] first = strs[i].toCharArray();
            char[] sec = strs[i + 1].toCharArray();
            int start = 0, end = 0;
            int j = 0, cnt = 0;
            for (int k = 0; k < min; k++) {
                if (first[k] != sec[k])
                    break;
                cnt++;
            }
            prefixLen = Math.min(cnt, prefixLen);

        }
        if (prefixLen == 0)
            return "";
        String prefix = strs[0].substring(0, prefixLen);

        return prefix;
    }
}
