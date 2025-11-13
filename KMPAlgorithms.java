public class KMPAlgorithms {


    private static int[] computeLPS(String pattern) {
        int m = pattern.length();
        int[] lps = new int[m];
        int len = 0;
        int i = 1;

        while (i < m) {
            if (pattern.charAt(i) == pattern.charAt(len)) {
                len++;
                lps[i] = len;
                i++;
            } else {
                if (len != 0) {
                    len = lps[len - 1];
                } else {
                    lps[i] = 0;
                    i++;
                }
            }
        }
        return lps;
    }


    public static void KMPSearch(String pattern, String text) {
        int n = text.length();
        int m = pattern.length();

        int[] lps = computeLPS(pattern);

        int i = 0;
        int j = 0;

        System.out.println("\nSearching for pattern: \"" + pattern + "\"");
        System.out.println("In text: \"" + text + "\"");

        while (i < n) {
            if (pattern.charAt(j) == text.charAt(i)) {
                i++;
                j++;
            }

            if (j == m) {
                System.out.println("Pattern found at index " + (i - j));
                j = lps[j - 1];
            } else if (i < n && pattern.charAt(j) != text.charAt(i)) {
                if (j != 0)
                    j = lps[j - 1];
                else
                    i++;
            }
        }

        if (j == 0) {
            System.out.println("No further matches found.");
        }
    }


    public static void main(String[] args) {

        String text1 = "abxabcabcaby";
        String pattern1 = "abcaby";
        KMPSearch(pattern1, text1);

        String text2 = "aaaaa";
        String pattern2 = "aa";
        KMPSearch(pattern2, text2);

        String text3 = "the quick brown fox jumps over the lazy dog";
        String pattern3 = "lazy";
        KMPSearch(pattern3, text3);
    }
}
