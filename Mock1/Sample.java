public class Sample {

    public static void main(String[] args) {
        String s1 = "Animesh";

        char ch [] = s1.toCharArray();
        int i = 0 ; int j = ch.length-1;

        while(i<j){
            char temp = ch[i];
            ch[i] = ch [j];
            ch[j] = temp;

            i++;
            j--;
        }
        System.out.println(new String(ch));
    }
}
