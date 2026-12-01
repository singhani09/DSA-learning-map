class ReverseVowels{
    public static void reverse(String s2){
        char [] ch = s2.toCharArray();
        int i = 0 ; int j = ch.length-1;
        while(i<j){
            char temp = ch[i];
            ch[i] = ch[j];
            ch[j]=temp;
            i++;
            j--;
        }
        System.out.print(new String(ch)+" ");

    }
    public static void main(String[] args) {
        String str = "India is a soverign democratic republic in South Asia";
        String rep = str.replaceAll("[^aeiouAEIOU ]", "");
        // String[] s1 = rep.split(" ");
        for(String s : rep.split(" ")){
            reverse(s);
        }
        


    }
        
    }





