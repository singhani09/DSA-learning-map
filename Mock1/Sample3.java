public class Sample3 {

    static void Reverse(String s){
        char [] ch = s.toCharArray();

        int i = 0; int j = ch.length-1;

        while(i<j){
            if(ch[i]!= ch[j]){
                System.out.println( new String (ch) + " "+ "Not a palindrome");
                return;
            }
            i++;j--;
        }
            

        System.out.println(new String(ch)+ " " +"is a palindrome");
    }
    public static void main(String[] args) {
        String str = "My mom knows Malyalam";

        String [] s1 = str.split(" ");

        for (int i = 0; i < s1.length; i++) {

            Reverse(s1[i]);


            
        }
    }
}

   