class Practice1{
    public static void main(String[] args) {
        String s = "my name is java";
        String[] str = s.split(" "); 
        int[] arr = new int[127];
        for(char x : s.toCharArray()){

        arr[x]++;

        }
        for (int i = 'a'; i <='z'; i++) {
            if(arr[i]!=0)
                System.out.println((char)i + " " +  arr[i]);
            
        }
    }
}
