class VowelFrequency{
    public static void main(String[] args) {
        String str = "java is programming language";
        String strReplace = str.replaceAll("[^aeiou ]", "");
        String [] s1 = strReplace.split(" ");
        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;
        String reMin =" ";
        String reMax = " ";
        for(String s:s1){
            if(s.length()>max){
                max = s.length();
                reMax = s;
            }
            if(s.length()<min){
                min = s.length();
                reMin = s;
            }
        }
    
            System.out.println("Max -->"+reMax + " "+ max);
            System.out.print("Min-->"+reMin+ " "+ min);

        
    }
}






         
        
            
        
    
