class Space{
    public static void main(String[] args) {
        String s = "overload ing";
        char[] ch = s.toCharArray();
        int i = 0; int j = ch.length-1;
        while(i<j){
        while(i<j && ch[i]==' '){
            i++;
        }
        while(i<j && ch[j]==' '){
            j--;
        }
        char temp = ch[i];
        ch[i]=ch[j];
        ch[j]=temp;
        System.out.println(new String(ch));
    }
}
}