class Practice{
    public static void palindrome(String s){
        char[] ch = s.toCharArray();
        int i = 0 ; int j = ch.length-1;
        while(i<j){
            if (ch[i]!=ch[j]){
                System.out.println("not a palindrome");
                return;
                
            }
            i++;
            j--;
        }
        System.out.println("palindrome");
    }
    public static void main(String[] args) {
        String str = " My mom knows malayalam";
        String [] s = str.trim().split(" ");
        for(int i = 0 ; i<s.length;i++){
            palindrome(s[i]);
        }
    }
}