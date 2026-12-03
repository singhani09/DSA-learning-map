import java.util.LinkedHashSet;
import java.util.Set;

class LongestNonRepeatingSubstring{
   static String print(Set<Character> set){
    String result = "";
    for(char ch : set){
    result += ch;
   }
   return result;
}
public static void main(String[] args){
    String str = "abbacde", result = "";
    int max = 0 , i = 0 , j = 0;
    Set <Character> set = new LinkedHashSet<Character>();
    while(i< str.length()){
        if(!set.contains(str.charAt(i)))
            {
            set.add(str.charAt(i));
            if(set.size() > max ){
                max = set.size();
                result = print(set);
            }
            i++;
        } 
        else
            {
            set.remove(str.charAt(j));
            j++;
        }
    }
    System.out.println(result);
    System.out.println("LongestNonRepeatingSubstring is "+" "+ max);
}
}
