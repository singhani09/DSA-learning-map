class LongestPalindrome {

    static boolean isPalindrome(String str) {
        int i = 0, j = str.length() - 1;
        while (i < j) {
            if (str.charAt(i) != str.charAt(j)) {
                return false;
            }
            i++;
            j--;
        }
        return true;
    }

    public static void main(String[] args) {
        String str = "ababbad", result = "";
        int max = 0;

        for (int i = 0; i < str.length(); i++) {
            for (int j = i + 1; j <= str.length(); j++) {
                String temp = str.substring(i, j);
                if (temp.length() > max && isPalindrome(temp)) {
                    max = temp.length();
                    result = temp;
                }
            }
        }
        System.out.println(result + " "+ max);
    }
}

