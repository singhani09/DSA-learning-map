class Consonent{
    public static boolean isVowel(char ch){
        return ch=='a'|| ch =='e' || ch =='i'||ch =='o'||ch =='u'; 
    }

    public static void main(String[] args) {
        String str = "overloading";
        char[] ch = str.toCharArray();
        int i = 0; int j = ch.length-1;
        while(i<j){
        while(i<j && isVowel(ch[i])){
            i++;
        }
        while(i<j&& isVowel(ch[j])){
            j--;

        }
        char temp = ch[i];
        ch[i]=ch[j];
        ch[j]=temp;
        i++;
        j--;
        
        
    }
    System.out.println(new String(ch));
}
    
}
/* Reverse only consonents */
