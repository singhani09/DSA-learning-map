class SpecialChar{
    

    public static void main(String[] args) {
        String str = "m$et@ho%d";
        char[] ch = str.toCharArray();
        int i = 0; int j = ch.length-1;
        while(i<j){
        while(i<j && (ch[i]>='A'&&ch[i]<='Z')|| (ch[i]>='a'&& ch[i]<='z')){
            i++;
        }
        while(i<j&&(ch[j]>='A'&&ch[j]<='Z')|| (ch[j]>='a'&& ch[j]<='z')){
            j--;

        }
        char temp = ch[i];
        ch[i]=ch[j];
        ch[j]=temp;
        i++;
        j--;
        System.out.println(new String(ch));
        
    }
    
}
}
