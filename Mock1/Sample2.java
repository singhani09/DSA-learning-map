public class Sample2 {
    public static void main(String[] args) {
        String str = "nice";
        char ch [] = str.toCharArray();
        int i = 0; int j = ch.length-1;
        while(i<j){
            if(ch[i]!=ch[j]){
                System.err.println("Not a palindrome");
                return;
            }
            i++; j--;
        }
        System.out.println("palindrome");

    }

}
